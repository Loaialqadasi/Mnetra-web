// MENTRA - Digital Mental Health Literacy Hub JavaScript

document.addEventListener('DOMContentLoaded', function() {
    // Initialize all components
    initializeNavigation();
    initializeAlerts();
    initializeForms();
    initializeChatbot();
    initializeAccessibility();
    initializeAnimations();
});

// Navigation functionality
function initializeNavigation() {
    // Active navigation highlighting
    const currentPath = window.location.pathname;
    const navLinks = document.querySelectorAll('.navbar-nav .nav-link');
    
    navLinks.forEach(link => {
        if (link.getAttribute('href') === currentPath) {
            link.classList.add('active');
        }
    });
    
    // Mobile navigation toggle
    const navbarToggler = document.querySelector('.navbar-toggler');
    const navbarCollapse = document.querySelector('.navbar-collapse');
    
    if (navbarToggler && navbarCollapse) {
        navbarToggler.addEventListener('click', function() {
            navbarCollapse.classList.toggle('show');
        });
    }
}

// Alert management
function initializeAlerts() {
    // Auto-dismiss alerts after 5 seconds
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(alert => {
        setTimeout(() => {
            if (alert && alert.parentNode) {
                alert.style.opacity = '0';
                setTimeout(() => {
                    alert.remove();
                }, 300);
            }
        }, 5000);
    });
}

// Form enhancements
function initializeForms() {
    // Form validation
    const forms = document.querySelectorAll('form');
    forms.forEach(form => {
        form.addEventListener('submit', function(event) {
            if (!form.checkValidity()) {
                event.preventDefault();
                event.stopPropagation();
            }
            form.classList.add('was-validated');
        });
    });
    
    // Password strength indicator
    const passwordInputs = document.querySelectorAll('input[type="password"]');
    passwordInputs.forEach(input => {
        input.addEventListener('input', function() {
            checkPasswordStrength(this);
        });
    });
    
    // Confirm password validation
    const confirmPasswordInputs = document.querySelectorAll('input[name="confirmPassword"]');
    confirmPasswordInputs.forEach(input => {
        input.addEventListener('input', function() {
            validatePasswordMatch(this);
        });
    });
}

// Password strength checker
function checkPasswordStrength(passwordInput) {
    const password = passwordInput.value;
    const strengthIndicator = document.getElementById('password-strength');
    
    if (!strengthIndicator) return;
    
    let strength = 0;
    let feedback = '';
    
    // Length check
    if (password.length >= 8) strength++;
    if (password.length >= 12) strength++;
    
    // Character variety checks
    if (/[a-z]/.test(password)) strength++;
    if (/[A-Z]/.test(password)) strength++;
    if (/[0-9]/.test(password)) strength++;
    if (/[^A-Za-z0-9]/.test(password)) strength++;
    
    // Determine strength level
    if (strength < 3) {
        feedback = 'Weak';
        strengthIndicator.className = 'password-strength weak';
    } else if (strength < 5) {
        feedback = 'Medium';
        strengthIndicator.className = 'password-strength medium';
    } else {
        feedback = 'Strong';
        strengthIndicator.className = 'password-strength strong';
    }
    
    strengthIndicator.textContent = `Password Strength: ${feedback}`;
}

// Password match validation
function validatePasswordMatch(confirmInput) {
    const passwordInput = document.querySelector('input[name="password"]');
    const password = passwordInput ? passwordInput.value : '';
    const confirmPassword = confirmInput.value;
    
    if (password !== confirmPassword) {
        confirmInput.setCustomValidity('Passwords do not match');
    } else {
        confirmInput.setCustomValidity('');
    }
}

// Chatbot functionality
function initializeChatbot() {
    const chatbotToggle = document.getElementById('chatbot-toggle');
    const chatbotWindow = document.getElementById('chatbot-window');
    const chatbotClose = document.getElementById('chatbot-close');
    const chatbotInput = document.getElementById('chatbot-input');
    const chatbotSend = document.getElementById('chatbot-send');
    const chatbotMessages = document.getElementById('chatbot-messages');
    
    if (!chatbotToggle) return;
    
    // Toggle chatbot window
    chatbotToggle.addEventListener('click', function() {
        if (chatbotWindow.style.display === 'flex') {
            chatbotWindow.style.display = 'none';
        } else {
            chatbotWindow.style.display = 'flex';
            chatbotInput.focus();
        }
    });
    
    // Close chatbot
    if (chatbotClose) {
        chatbotClose.addEventListener('click', function() {
            chatbotWindow.style.display = 'none';
        });
    }
    
    // Send message
    if (chatbotSend && chatbotInput) {
        chatbotSend.addEventListener('click', sendChatbotMessage);
        chatbotInput.addEventListener('keypress', function(e) {
            if (e.key === 'Enter') {
                sendChatbotMessage();
            }
        });
    }
    
    function sendChatbotMessage() {
        const message = chatbotInput.value.trim();
        if (!message) return;
        
        // Add user message
        addChatbotMessage(message, 'user');
        chatbotInput.value = '';
        
        // Show typing indicator
        showTypingIndicator();
        
        // Send to server
        fetch('/chatbot/message', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'X-Requested-With': 'XMLHttpRequest'
            },
            body: JSON.stringify({ message: message })
        })
        .then(response => response.json())
        .then(data => {
            hideTypingIndicator();
            addChatbotMessage(data.response, 'bot');
        })
        .catch(error => {
            hideTypingIndicator();
            addChatbotMessage('Sorry, I encountered an error. Please try again.', 'bot');
            console.error('Chatbot error:', error);
        });
    }
    
    function addChatbotMessage(message, sender) {
        const messageDiv = document.createElement('div');
        messageDiv.className = `message ${sender}`;
        
        const bubbleDiv = document.createElement('div');
        bubbleDiv.className = 'message-bubble';
        bubbleDiv.textContent = message;
        
        messageDiv.appendChild(bubbleDiv);
        chatbotMessages.appendChild(messageDiv);
        
        // Scroll to bottom
        chatbotMessages.scrollTop = chatbotMessages.scrollHeight;
    }
    
    function showTypingIndicator() {
        const typingDiv = document.createElement('div');
        typingDiv.className = 'message bot typing-indicator';
        typingDiv.innerHTML = '<div class="message-bubble">Typing...</div>';
        chatbotMessages.appendChild(typingDiv);
        chatbotMessages.scrollTop = chatbotMessages.scrollHeight;
    }
    
    function hideTypingIndicator() {
        const typingIndicator = chatbotMessages.querySelector('.typing-indicator');
        if (typingIndicator) {
            typingIndicator.remove();
        }
    }
}

// Accessibility features
function initializeAccessibility() {
    // Theme toggle
    const themeToggle = document.getElementById('theme-toggle');
    if (themeToggle) {
        themeToggle.addEventListener('click', function() {
            document.body.classList.toggle('dark-theme');
            localStorage.setItem('theme', document.body.classList.contains('dark-theme') ? 'dark' : 'light');
        });
    }
    
    // Load saved theme
    const savedTheme = localStorage.getItem('theme');
    if (savedTheme === 'dark') {
        document.body.classList.add('dark-theme');
    }
    
    // Font size controls
    const fontSizeControls = document.querySelectorAll('.font-size-control');
    fontSizeControls.forEach(control => {
        control.addEventListener('click', function() {
            const size = this.dataset.size;
            document.body.className = document.body.className.replace(/\b(small|medium|large)-text\b/g, '');
            if (size !== 'medium') {
                document.body.classList.add(`${size}-text`);
            }
            localStorage.setItem('fontSize', size);
        });
    });
    
    // Load saved font size
    const savedFontSize = localStorage.getItem('fontSize');
    if (savedFontSize && savedFontSize !== 'medium') {
        document.body.classList.add(`${savedFontSize}-text`);
    }
    
    // High contrast toggle
    const contrastToggle = document.getElementById('contrast-toggle');
    if (contrastToggle) {
        contrastToggle.addEventListener('click', function() {
            document.body.classList.toggle('high-contrast');
            localStorage.setItem('highContrast', document.body.classList.contains('high-contrast'));
        });
    }
    
    // Load saved contrast setting
    const savedContrast = localStorage.getItem('highContrast');
    if (savedContrast === 'true') {
        document.body.classList.add('high-contrast');
    }
}

// Animation utilities
function initializeAnimations() {
    // Intersection Observer for fade-in animations
    const observerOptions = {
        threshold: 0.1,
        rootMargin: '0px 0px -50px 0px'
    };
    
    const observer = new IntersectionObserver(function(entries) {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('fade-in');
                observer.unobserve(entry.target);
            }
        });
    }, observerOptions);
    
    // Observe elements with animation classes
    const animatedElements = document.querySelectorAll('.animate-on-scroll');
    animatedElements.forEach(el => observer.observe(el));
}

// Utility functions
function showLoading(element) {
    if (element) {
        element.innerHTML = '<div class="spinner"></div>';
        element.disabled = true;
    }
}

function hideLoading(element, originalText) {
    if (element) {
        element.innerHTML = originalText;
        element.disabled = false;
    }
}

function showNotification(message, type = 'info') {
    const notification = document.createElement('div');
    notification.className = `alert alert-${type} alert-dismissible fade show position-fixed`;
    notification.style.cssText = 'top: 20px; right: 20px; z-index: 9999; min-width: 300px;';
    notification.innerHTML = `
        ${message}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    `;
    
    document.body.appendChild(notification);
    
    // Auto-remove after 5 seconds
    setTimeout(() => {
        if (notification.parentNode) {
            notification.remove();
        }
    }, 5000);
}

// Quiz functionality
function initializeQuiz() {
    const quizForm = document.getElementById('quiz-form');
    const questionCards = document.querySelectorAll('.question-card');
    const progressBar = document.querySelector('.quiz-progress-bar');
    
    if (!quizForm) return;
    
    let currentQuestion = 0;
    const totalQuestions = questionCards.length;
    
    // Show first question
    showQuestion(currentQuestion);
    
    // Next/Previous buttons
    document.addEventListener('click', function(e) {
        if (e.target.classList.contains('next-question')) {
            if (currentQuestion < totalQuestions - 1) {
                currentQuestion++;
                showQuestion(currentQuestion);
            }
        } else if (e.target.classList.contains('prev-question')) {
            if (currentQuestion > 0) {
                currentQuestion--;
                showQuestion(currentQuestion);
            }
        }
    });
    
    function showQuestion(index) {
        questionCards.forEach((card, i) => {
            card.style.display = i === index ? 'block' : 'none';
        });
        
        // Update progress
        const progress = ((index + 1) / totalQuestions) * 100;
        if (progressBar) {
            progressBar.style.width = `${progress}%`;
        }
    }
}

// Screening functionality
function initializeScreening() {
    const screeningForm = document.getElementById('screening-form');
    if (!screeningForm) return;
    
    const questions = screeningForm.querySelectorAll('.screening-question');
    const progressBar = document.querySelector('.screening-progress-bar');
    
    // Update progress as questions are answered
    screeningForm.addEventListener('change', function() {
        const answeredQuestions = screeningForm.querySelectorAll('input:checked').length;
        const progress = (answeredQuestions / questions.length) * 100;
        
        if (progressBar) {
            progressBar.style.width = `${progress}%`;
        }
    });
}

// Resource rating functionality
function initializeResourceRating() {
    const ratingStars = document.querySelectorAll('.rating-star');
    
    ratingStars.forEach(star => {
        star.addEventListener('click', function() {
            const rating = parseInt(this.dataset.rating);
            const resourceId = this.dataset.resourceId;
            
            // Update visual rating
            updateStarRating(this.parentNode, rating);
            
            // Submit rating
            submitResourceRating(resourceId, rating);
        });
        
        star.addEventListener('mouseover', function() {
            const rating = parseInt(this.dataset.rating);
            updateStarRating(this.parentNode, rating, true);
        });
        
        star.addEventListener('mouseout', function() {
            const currentRating = parseInt(this.parentNode.dataset.currentRating) || 0;
            updateStarRating(this.parentNode, currentRating);
        });
    });
}

function updateStarRating(container, rating, isHover = false) {
    const stars = container.querySelectorAll('.rating-star');
    stars.forEach((star, index) => {
        if (index < rating) {
            star.classList.add(isHover ? 'hover' : 'active');
            star.classList.remove(isHover ? 'active' : 'hover');
        } else {
            star.classList.remove('active', 'hover');
        }
    });
    
    if (!isHover) {
        container.dataset.currentRating = rating;
    }
}

function submitResourceRating(resourceId, rating) {
    fetch(`/feedback/resource/${resourceId}`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
            'X-Requested-With': 'XMLHttpRequest'
        },
        body: `rating=${rating}&message=Resource rating`
    })
    .then(response => {
        if (response.ok) {
            showNotification('Thank you for your rating!', 'success');
        } else {
            showNotification('Failed to submit rating. Please try again.', 'error');
        }
    })
    .catch(error => {
        console.error('Rating error:', error);
        showNotification('Failed to submit rating. Please try again.', 'error');
    });
}

// Initialize specific page functionality based on current page
function initializePageSpecific() {
    const path = window.location.pathname;
    
    if (path.includes('/quiz/')) {
        initializeQuiz();
    } else if (path.includes('/screening/')) {
        initializeScreening();
    } else if (path.includes('/learning/')) {
        initializeResourceRating();
    }
}

// Call page-specific initialization
document.addEventListener('DOMContentLoaded', initializePageSpecific);

// Global error handler
window.addEventListener('error', function(e) {
    console.error('JavaScript error:', e.error);
    // Could send error reports to server here
});

// Service worker registration (for offline functionality)
if ('serviceWorker' in navigator) {
    window.addEventListener('load', function() {
        navigator.serviceWorker.register('/sw.js')
            .then(function(registration) {
                console.log('ServiceWorker registration successful');
            })
            .catch(function(err) {
                console.log('ServiceWorker registration failed');
            });
    });
}