package com.scm.smartcontactmanager.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;
import com.scm.smartcontactmanager.helpers.AppConstants;
import com.scm.smartcontactmanager.services.ImageService;

@Service
public class ImageServiceImpl implements ImageService {

  private Cloudinary cloudinary;

  public ImageServiceImpl(Cloudinary cloudinary) {
    this.cloudinary = cloudinary;
  }

  @Override
  public String uploadImage(MultipartFile contactImage,String filename) {


     // If no image selected → return default avatar
    if (contactImage == null || contactImage.isEmpty()) {
        return "https://www.shutterstock.com/image-vector/default-avatar-profile-icon-transparent-600nw-2534623321.jpg";
    }

    try {
      byte[] data = new byte[contactImage.getInputStream().available()];
      contactImage.getInputStream().read(data);
      cloudinary.uploader().upload(data, ObjectUtils.asMap("public_id",filename));
    } catch (Exception e) {
      e.printStackTrace();
     throw new RuntimeException("Cloudinary upload failed", e);
      
    }

    return this.getUrlFromPublicId(filename);
  }

  @Override
  public String getUrlFromPublicId(String publicId) {
    return cloudinary
        .url()
        .transformation(new Transformation<>()
            .width(AppConstants.CONTACT_IMAGE_WIDTH)
            .height(AppConstants.CONTACT_IMAGE_HEIGHT)
            .crop(AppConstants.CONTACT_IMAGE_CROP))
        .generate(publicId);
  }

}
