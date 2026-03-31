const BASE_URL = "http://localhost:8080";

// ===============================
// POPUP
// ===============================
function showPopup(message, type = "info") {
  const popup = document.getElementById("popup");
  if (!popup) return;

  popup.innerText = message;
  popup.className = `custom-popup ${type}`;
  popup.style.display = "block";

  setTimeout(() => {
    popup.style.display = "none";
  }, 2500);
}

function showBlockedScreen() {
  const overlay = document.getElementById("blockOverlay");
  if (overlay) {
    overlay.style.display = "flex";
  }
}

function logoutUser() {
  localStorage.removeItem("loggedInUser");
  localStorage.removeItem("signupEmail");
  window.location.href = "signup.html";
}

// ===============================
// 1) SIGNUP → password.html
// ===============================
const signupForm = document.getElementById("signupForm");

if (signupForm) {
  signupForm.addEventListener("submit", async function (e) {
    e.preventDefault();

    const name = document.getElementById("name").value.trim();
    const email = document.getElementById("email").value.trim();
    const phone = document.getElementById("phone").value.trim();
    const gender = document.getElementById("gender").value;

    const signupData = { name, email, phone, gender };

    try {
      const response = await fetch(`${BASE_URL}/api/auth/signup`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(signupData)
      });

      const result = await response.json();
      console.log("Signup Response:", result);

      if (result.success) {
        localStorage.setItem("signupEmail", email);
        showPopup("Signup successful!", "success");

        setTimeout(() => {
          window.location.href = "password.html";
        }, 1200);
      } else {
        showPopup(result.message || "Signup failed!", "error");
      }
    } catch (error) {
      console.error("Signup Error:", error);
      showPopup("Error connecting to backend!", "error");
    }
  });
}

// ===============================
// 2) PASSWORD SET → login.html
// ===============================
const setPasswordForm = document.getElementById("setPasswordForm");

if (setPasswordForm) {
  window.addEventListener("load", function () {
    const savedEmail = localStorage.getItem("signupEmail");
    const setEmailField = document.getElementById("setEmail");

    if (savedEmail && setEmailField) {
      setEmailField.value = savedEmail;
    }
  });

  setPasswordForm.addEventListener("submit", async function (e) {
    e.preventDefault();

    const email = document.getElementById("setEmail").value.trim();
    const password = document.getElementById("password").value.trim();
    const confirmPassword = document.getElementById("confirmPassword").value.trim();

    if (!email || !password || !confirmPassword) {
      showPopup("All fields are required!", "warning");
      return;
    }

    if (password !== confirmPassword) {
      showPopup("Passwords do not match!", "warning");
      return;
    }

    const passwordData = { email, password, confirmPassword };

    try {
      const response = await fetch(`${BASE_URL}/api/auth/set-password`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(passwordData)
      });

      const result = await response.json();
      console.log("Set Password Response:", result);

      if (result.success) {
        showPopup("Password saved successfully!", "success");

        setTimeout(() => {
          window.location.href = "login.html";
        }, 1200);
      } else {
        showPopup(result.message || "Password save failed!", "error");
      }
    } catch (error) {
      console.error("Set Password Error:", error);
      showPopup("Error connecting to backend!", "error");
    }
  });
}

// ===============================
// 3) LOGIN → comment.html
// ===============================
const loginForm = document.getElementById("loginForm");

if (loginForm) {
  loginForm.addEventListener("submit", async function (e) {
    e.preventDefault();

    const name = document.getElementById("loginName").value.trim();
    const email = document.getElementById("loginEmail").value.trim();
    const password = document.getElementById("loginPassword").value.trim();

    const loginData = { name, email, password };

    try {
      const response = await fetch(`${BASE_URL}/api/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(loginData)
      });

      const result = await response.json();
      console.log("Login Response:", result);

      if (result.success) {
        localStorage.setItem("loggedInUser", JSON.stringify(result.data));
        showPopup("Login successful!", "success");

        setTimeout(() => {
          window.location.href = "comment.html";
        }, 1200);
      } else {
        if (result.message === "User is blocked") {
          showBlockedScreen();
        } else {
          showPopup(result.message || "Login failed!", "error");
        }
      }
    } catch (error) {
      console.error("Login Error:", error);
      showPopup("Error connecting to backend!", "error");
    }
  });
}

// ===============================
// 6) FORGOT PASSWORD → login.html
// ===============================
const forgotPasswordForm = document.getElementById("forgotPasswordForm");

if (forgotPasswordForm) {
  forgotPasswordForm.addEventListener("submit", async function (e) {
    e.preventDefault();

    const email = document.getElementById("forgotEmail").value.trim();
    const password = document.getElementById("newPassword").value.trim();
    const confirmPassword = document.getElementById("forgotConfirmPassword").value.trim();

    if (!email || !password || !confirmPassword) {
      showPopup("All fields are required!", "warning");
      return;
    }

    if (password !== confirmPassword) {
      showPopup("Passwords do not match!", "warning");
      return;
    }

    const forgotData = { email, password, confirmPassword };

    try {
      const response = await fetch(`${BASE_URL}/api/auth/forgot-password`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(forgotData)
      });

      const result = await response.json();
      console.log("Forgot Password Response:", result);

      if (result.success) {
        showPopup("Password reset successful!", "success");

        setTimeout(() => {
          window.location.href = "login.html";
        }, 1200);
      } else {
        showPopup(result.message || "Password reset failed!", "error");
      }
    } catch (error) {
      console.error("Forgot Password Error:", error);
      showPopup("Error connecting to backend!", "error");
    }
  });
}

// ===============================
// 4) COMMENT CHECK
// 5) LOGOUT
// ===============================
const commentForm = document.getElementById("commentForm");

if (commentForm) {
  let loggedInUser = JSON.parse(localStorage.getItem("loggedInUser"));

  if (!loggedInUser) {
    window.location.href = "login.html";
  } else {
    const welcomeUser = document.getElementById("welcomeUser");
    const commentCount = document.getElementById("commentCount");
    const blockStatus = document.getElementById("blockStatus");

    if (welcomeUser) {
      welcomeUser.innerText = `Welcome, ${loggedInUser.name}`;
    }

    if (commentCount) {
      commentCount.innerText = `${loggedInUser.bullyingCount || 0}/5`;
    }

    if (blockStatus) {
      blockStatus.innerText = loggedInUser.blocked ? "User is blocked." : "User is active.";
    }

    if (loggedInUser.blocked) {
      showBlockedScreen();
    }
  }

  commentForm.addEventListener("submit", async function (e) {
    e.preventDefault();

    loggedInUser = JSON.parse(localStorage.getItem("loggedInUser"));

    const commentText = document.getElementById("commentText").value.trim();
    const resultMessage = document.getElementById("resultMessage");

    if (!commentText) {
      showPopup("Please enter a comment!", "warning");
      return;
    }

    try {
      const response = await fetch(`${BASE_URL}/api/comments/check`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          email: loggedInUser.email,
          comment: commentText
        })
      });

      const result = await response.json();
      console.log("Comment Response:", result);

      if (result.success) {
        const updatedUser = result.data;
        localStorage.setItem("loggedInUser", JSON.stringify(updatedUser));

        document.getElementById("commentCount").innerText = `${updatedUser.bullyingCount}/5`;
        document.getElementById("blockStatus").innerText = updatedUser.blocked
          ? "User is blocked."
          : "User is active.";

        if (updatedUser.blocked) {
          resultMessage.innerText = "Bullying comment detected. User blocked.";
          showPopup("User blocked after 5 bullying comments!", "error");

          setTimeout(() => {
            showBlockedScreen();
          }, 1200);
          return;
        }

        if (result.message.toLowerCase().includes("safe")) {
          resultMessage.innerText = "Wow.. Safe Comment";
          showPopup("Wow.. Safe Comment", "success");
        } else {
          resultMessage.innerText = "Bullying Comment Detected";
          showPopup("Bullying Comment Detected", "warning");
        }

        document.getElementById("commentText").value = "";
      } else {
        showPopup(result.message || "Comment check failed!", "error");
      }
    } catch (error) {
      console.error("Comment Error:", error);
      showPopup("Error connecting to backend!", "error");
    }
  });
}