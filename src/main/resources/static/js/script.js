document.addEventListener("DOMContentLoaded", () => {
    console.log("Script loaded");

    const html = document.documentElement;
    const btn = document.getElementById("theme_change_button");
    if (!btn) return;

    const textSpan = btn.querySelector("span");
    if (!textSpan) return;

    // Load saved theme
    const savedTheme = localStorage.getItem("theme") || "light";
    html.classList.remove("light", "dark");
    html.classList.add(savedTheme);
    updateButtonText(savedTheme);

    btn.addEventListener("click", () => {
        const isDark = html.classList.contains("dark");

        if (isDark) {
            html.classList.remove("dark");
            html.classList.add("light");
            localStorage.setItem("theme", "light");
            updateButtonText("light");
        } else {
            html.classList.remove("light");
            html.classList.add("dark");
            localStorage.setItem("theme", "dark");
            updateButtonText("dark");
        }
    });

    function updateButtonText(theme) {
        textSpan.textContent = theme === "dark" ? "Light" : "Dark";
    }
});
