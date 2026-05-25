package com.mycompany.chatapp;

public class Login {

    // User details
    private String username;
    private String password;
    private String phoneNumber;

    // 1. CHECK USERNAME
    // Username must contain an underscore
    // Username must not be longer than 10 characters
    public boolean checkUserName(String username) {

        return username.contains("_") &&
               username.length() <= 5;
    }

    // 2. CHECK PASSWORD COMPLEXITY
    // Password must:
    // - Be at least 8 characters long
    // - Have at least 1 capital letter
    // - Have at least 1 number
    // - Have at least 1 special character
    public boolean checkPasswordComplexity(String password) {

        if (password.length() < 8) {
            return false;
        }

        int capitalCount = 0;
        int numberCount = 0;
        int specialCount = 0;

        for (int i = 0; i < password.length(); i++) {

            char c = password.charAt(i);

            if (Character.isUpperCase(c)) {
                capitalCount++;
            }
            else if (Character.isDigit(c)) {
                numberCount++;
            }
            else if (!Character.isLetterOrDigit(c)) {
                specialCount++;
            }
        }

        return capitalCount >= 1 &&
               numberCount >= 1 &&
               specialCount >= 1;
    }

    // 3. CHECK CELL PHONE NUMBER
    // Must start with +27 and have 9 digits after it
    public boolean checkCellPhoneNumber(String phone) {

        return phone.matches("\\+27\\d{9}");
    }

    // 4. REGISTER USER
    public String registerUser(String username,
                               String password,
                               String phoneNumber) {

        if (!checkUserName(username)) {

            return "Username is not correctly formatted. "
                    + "Please ensure it contains an underscore "
                    + "and is no more than 10 characters long.";
        }

        if (!checkPasswordComplexity(password)) {

            return "Password is not correctly formatted. "
                    + "Please ensure it contains at least "
                    + "8 characters, one capital letter, "
                    + "one number, and one special character.";
        }

        if (!checkCellPhoneNumber(phoneNumber)) {

            return "Cell phone number incorrectly formatted "
                    + "or does not contain the international code.";
        }

        // Save details if all validations pass
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;

        return "User registered successfully.";
    }

    // 5. LOGIN USER
    public boolean loginUser(String username, String password) {

        return this.username != null &&
               this.username.equals(username) &&
               this.password.equals(password);
    }

    // 6. RETURN LOGIN STATUS
    public String returnLoginStatus(boolean success) {

        if (success) {

            return "Welcome " + this.username
                    + ", it is great to see you again.";
        }
        else {

            return "Username or password incorrect, "
                    + "please try again.";
        }
    }
}