package com.scm.smartcontactmanager.UserRepositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.scm.smartcontactmanager.entities.Contact;
import com.scm.smartcontactmanager.entities.User;

public interface ContactRepo extends JpaRepository<Contact, String> {

    // find the contact by user
    Page<Contact> findByUser(User user, Pageable pageable);

    // custom query methods to get all contacts of a user
    @Query("SELECT c FROM Contact c WHERE c.user.id = :userId")
    List<Contact> findByUserId(@Param("userId") String userId);

    Page<Contact> findByUserAndNameContaining(User user,String nameKeyword,Pageable pageable);

    Page<Contact> findByUserAndEmailContaining(User user,String emailKeyword,Pageable pageable);

    Page<Contact> findByUserAndPhoneNumberContaining(User user,String phoneKeyword,Pageable pageable);

}
