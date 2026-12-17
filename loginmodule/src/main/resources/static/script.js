// Registration Form
const registerForm = document.getElementById("registerForm");

if (registerForm) {
    registerForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        const user = {
            name: document.getElementById("name").value,
            email: document.getElementById("email").value,
            password: document.getElementById("password").value
        };

        try {
            const response = await fetch("/api/auth/register", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(user)
            });

            if (response.ok) {
                alert("Registration successful!");
                window.location.href = "login.html";
            } else {
                alert("Registration failed. Please try again.");
            }
        } catch (error) {
            alert("Server connection failed.");
        }
    });
}


// Login Form
const loginForm = document.getElementById("loginForm");
const otpForm = document.getElementById("otpForm");
const message = document.getElementById("message");

let loginEmail = "";

if (loginForm) {
    loginForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        loginEmail = document.getElementById("email").value;

        const password = document.getElementById("password").value;

        try {
            const response = await fetch("/api/auth/login", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    email: loginEmail,
                    password: password
                })
            });

            const data = await response.json();

            if (response.ok) {
                loginForm.style.display = "none";
                otpForm.style.display = "block";

                message.textContent = data.message;
            } else {
                message.textContent = data.message || "Login failed.";
            }

        } catch (error) {
            message.textContent = "Server connection failed.";
        }
    });
}


// OTP Verification
if (otpForm) {
    otpForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        const otp = document.getElementById("otp").value;

        try {
            const response = await fetch("/api/auth/verify-otp", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    email: loginEmail,
                    otp: otp
                })
            });

            const data = await response.json();

            if (response.ok) {
                message.textContent = "OTP verified successfully!";

                window.location.href = "dashboard.html";
            } else {
                message.textContent = data.message || "Invalid OTP.";
            }

        } catch (error) {
            message.textContent = "Server connection failed.";
        }
    });
}


// Logout
function logout() {
    window.location.href = "/logout";
}