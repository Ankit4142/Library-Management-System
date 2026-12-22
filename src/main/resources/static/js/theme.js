// Apply saved theme when page loads
const savedTheme = localStorage.getItem("library-theme") || "light";

document.documentElement.setAttribute("data-theme", savedTheme);

// Toggle Dark / Light Mode
function toggleTheme() {
    const currentTheme = document.documentElement.getAttribute("data-theme");

    const newTheme = currentTheme === "dark" ? "light" : "dark";

    document.documentElement.setAttribute("data-theme", newTheme);

    localStorage.setItem("library-theme", newTheme);
}