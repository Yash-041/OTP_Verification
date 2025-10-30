<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8" />
        <title>OTP Verification</title>
        <style>
            @import url("https://fonts.googleapis.com/css2?family=Roboto:wght@300;400;500;700&display=swap");

            body {
                font-family: "Roboto", sans-serif;
                background: #f4f4f9;
                margin: 0;
                padding: 0;
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
                color: #333;
            }

            .container {
                background: #ffffff;
                padding: 40px 50px;
                border-radius: 10px;
                box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
                text-align: center;
                width: 400px;
            }

            h2 {
                margin-bottom: 20px;
                font-size: 26px;
                font-weight: 500;
                color: #444;
            }

            label {
                display: block;
                margin-bottom: 10px;
                font-weight: 400;
                font-size: 14px;
                color: #555;
            }

            input[type="text"] {
                width: 100%;
                padding: 12px;
                margin-bottom: 20px;
                border: 1px solid #ddd;
                border-radius: 6px;
                font-size: 16px;
                outline: none;
                background: #f9f9f9;
                color: #333;
                transition: border-color 0.3s ease;
            }

            input[type="text"]:focus {
                border-color: #007bff;
            }

            input[type="text"]::placeholder {
                color: #aaa;
            }

            button {
                background: #007bff;
                color: #fff;
                border: none;
                padding: 12px 20px;
                border-radius: 6px;
                cursor: pointer;
                font-size: 16px;
                font-weight: 500;
                transition: background 0.3s ease;
            }

            button:hover {
                background: #0056b3;
            }

            .error {
                color: #d9534f;
                font-size: 13px;
                margin-top: -15px;
                margin-bottom: 15px;
                display: none;
            }

            .success {
                color: #5cb85c;
                font-size: 14px;
                margin-top: 10px;
                display: none;
            }

            .animation {
                width: 70px;
                height: 70px;
                margin: 0 auto 20px;
                border: 4px solid rgba(0, 123, 255, 0.2);
                border-top: 4px solid #007bff;
                border-radius: 50%;
                animation: spin 1s linear infinite;
            }

            @keyframes spin {
                0% {
                    transform: rotate(0deg);
                }
                100% {
                    transform: rotate(360deg);
                }
            }
        </style>
        <script>
            function validateForm() {
                const otpInput = document.getElementById("otp");
                const errorMessage = document.getElementById("error-message");
                const successMessage = document.getElementById("success-message");

                if (otpInput.value.trim() === "" || isNaN(otpInput.value)) {
                    errorMessage.style.display = "block";
                    errorMessage.textContent = "Please enter a valid numeric OTP.";
                    successMessage.style.display = "none";
                    return false;
                }

                errorMessage.style.display = "none";
                successMessage.style.display = "block";
                successMessage.textContent = "OTP is valid!";
                return true;
            }
        </script>
    </head>
    <body>
        <div class="container">
            <div class="animation"></div>
            <h2>OTP Verification</h2>
            <form
                action="Verify_OTPservlet"
                method="post"
                onsubmit="return validateForm()"
            >
                <label for="otp">Enter OTP:</label>
                <input type="text" id="otp" name="otp" placeholder="Enter your OTP" required />
                <div id="error-message" class="error">
                    Please enter a valid numeric OTP.
                </div>
                <div id="success-message" class="success">OTP is valid!</div>
                <button type="submit">Verify</button>
            </form>
        </div>
    </body>
</html>
