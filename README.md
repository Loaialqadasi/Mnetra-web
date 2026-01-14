# MENTRA - Digital Mental Health Literacy Hub

A comprehensive web application designed to support university students' mental health through education, self-assessment, AI assistance, and professional referrals.

## 🎯 Project Overview

MENTRA (Mental Health Literacy Hub) is a Spring MVC-based web application developed for the SECJ 3303 Internet Programming course. The platform addresses the growing mental health challenges among university students by providing accessible, stigma-free digital support.

### 🏆 Team Members & Module Responsibilities

| Member | Student ID | Modules |
|--------|------------|---------|
| **Tang Shuhan** | A23CS4058 | User Account & Personalization, Accessibility & Settings |
| **Razan Salah Eldeen Ahmed** | A23CS4052 | Admin Dashboard, Learning & Awareness |
| **Sumaita Alam** | A23CS4056 | AI Chatbot, Feedback |
| **Vasila Shujav Uddin** | A23EC9012 | Referral & Counselling, Self-Screening |

## 🚀 Features

### Core Modules

1. **User Account & Personalization Module** (Tang)
   - User registration and authentication
   - Profile management and customization
   - Personal preferences and settings

2. **Accessibility & Settings Module** (Tang)
   - Dark/Light theme toggle
   - Font size adjustment (Small/Medium/Large)
   - High contrast mode
   - Text-to-speech support
   - Multi-language support

3. **Admin Dashboard Module** (Razan)
   - User activity monitoring
   - System analytics and reporting
   - Content management
   - User management

4. **Learning & Awareness Module** (Razan)
   - Educational resources (articles, videos, guides)
   - Interactive quizzes
   - Progress tracking and badges
   - Resource categorization and search

5. **AI Chatbot Module** (Sumaita)
   - Rule-based conversational AI
   - Mental health guidance and tips
   - Crisis detection and response
   - 24/7 availability

6. **Feedback Module** (Sumaita)
   - User feedback collection
   - Rating system for resources
   - Admin response management
   - Feedback analytics

7. **Referral & Counselling Module** (Vasila)
   - Professional referral requests
   - PsyCare Gateway integration (simulated)
   - Appointment scheduling
   - Urgency level assessment

8. **Self-Screening Module** (Vasila)
   - DASS-21, PHQ-9, GAD-7 assessments
   - Automated scoring and interpretation
   - Results tracking and history
   - Risk level identification

## 🛠️ Technology Stack

### Backend
- **Framework**: Spring MVC 5.3.23 (NOT Spring Boot)
- **Security**: Spring Security 5.7.5
- **ORM**: Hibernate 5.6.15
- **Database**: MySQL 8.0
- **Connection Pool**: Apache Commons DBCP2
- **Build Tool**: Maven 3.8+

### Frontend
- **Template Engine**: Thymeleaf 3.0.15
- **CSS Framework**: Bootstrap 5.3.0
- **Icons**: Font Awesome 6.0.0
- **JavaScript**: Vanilla JS (ES6+)

### Development Tools
- **Java Version**: 11+
- **Server**: Apache Tomcat 9.0+
- **Database**: MySQL with phpMyAdmin (XAMPP)

## 📋 Prerequisites

Before running the application, ensure you have:

1. **Java Development Kit (JDK) 11 or higher**
2. **Apache Maven 3.6+**
3. **MySQL 8.0+** (via XAMPP recommended)
4. **Apache Tomcat 9.0+**
5. **IDE** (IntelliJ IDEA, Eclipse, or VS Code)

## 🔧 Installation & Setup

### 1. Database Setup

1. Start XAMPP and ensure MySQL is running
2. Open phpMyAdmin (http://localhost/phpmyadmin)
3. Create the database and tables:
   ```sql
   -- Run the schema creation script
   SOURCE /path/to/mentra-app/database/mentra_schema.sql;
   
   -- Insert sample data
   SOURCE /path/to/mentra-app/database/sample_data.sql;
   ```

### 2. Application Configuration

1. Clone or download the project
2. Update database configuration in `src/main/resources/db.properties` (recommended):
   - Default XAMPP values are already set (`root` / empty password)
   - If your MySQL root user has a password, set `db.password=...`
   - You can also override at runtime via JVM system properties like `-Ddb.password=...`

### 3. Build and Deploy

1. **Using Maven:**
   ```bash
   cd mentra-app
   mvn clean compile
   mvn war:war
   ```

   Or run locally via Jetty (Servlet 4.0 compatible):
   ```bash
   mvn clean package
   mvn jetty:run-war
   ```

2. **Deploy to Tomcat:**
   - Copy the generated WAR file to Tomcat's `webapps` directory
   - Start Tomcat server
   - Access the application at `http://localhost:8080/mentra-app`

3. **Using IDE:**
   - Import as Maven project
   - Configure Tomcat server
   - Run the application

## 🎮 Usage

### Default Login Credentials

| Role | Username | Password | Email |
|------|----------|----------|-------|
| Admin | admin | password123 | admin@mentra.com |
| Student | john_doe | password123 | john.doe@student.utm.my |
| Student | jane_smith | password123 | jane.smith@student.utm.my |

### User Journey

1. **Registration/Login**: Create account or login with existing credentials
2. **Dashboard**: View personalized dashboard with quick actions
3. **Learning**: Explore mental health resources and take quizzes
4. **Self-Screening**: Complete mental health assessments
5. **AI Chat**: Interact with the chatbot for immediate support
6. **Feedback**: Provide feedback on resources and services
7. **Professional Help**: Request referrals when needed

## 📁 Project Structure

```
mentra-app/
├── database/
│   ├── mentra_schema.sql          # Database schema
│   └── sample_data.sql            # Sample data
├── src/main/
│   ├── java/com/mentra/
│   │   ├── controller/            # Spring MVC Controllers
│   │   ├── model/                 # Entity classes
│   │   ├── dao/                   # Data Access Objects
│   │   ├── service/               # Service layer
│   │   └── config/                # Configuration classes
│   ├── resources/                 # Configuration files
│   └── webapp/
│       ├── WEB-INF/
│       │   ├── spring/            # Spring configuration
│       │   └── views/             # Thymeleaf templates
│       ├── css/                   # Stylesheets
│       ├── js/                    # JavaScript files
│       └── images/                # Static images
├── pom.xml                        # Maven configuration
└── README.md                      # This file
```

## 🔒 Security Features

- **Authentication**: Spring Security with BCrypt password encoding
- **Authorization**: Role-based access control (STUDENT/ADMIN)
- **Session Management**: Secure session handling
- **CSRF Protection**: Cross-Site Request Forgery protection
- **Data Validation**: Input validation and sanitization

## 🎨 UI/UX Features

- **Responsive Design**: Mobile-friendly interface
- **Accessibility**: WCAG 2.1 compliant features
- **Dark/Light Theme**: User preference-based theming
- **Progressive Enhancement**: Works without JavaScript
- **Loading States**: User feedback during operations

## 📊 Database Schema

The application uses a comprehensive database schema with the following key entities:

- **Users & Preferences**: User accounts and personalization settings
- **Learning Resources**: Educational content and quizzes
- **Screening Assessments**: Mental health assessment tools
- **Chatbot Conversations**: AI interaction logs
- **Feedback & Referrals**: User feedback and professional referrals
- **Activity Logs**: User activity tracking

## 🧪 Testing

### Manual Testing Checklist

- [ ] User registration and login
- [ ] Profile management and settings
- [ ] Resource browsing and quiz taking
- [ ] Self-screening assessments
- [ ] Chatbot interactions
- [ ] Feedback submission
- [ ] Admin dashboard functionality
- [ ] Responsive design on different devices

## 🚀 Deployment

### Production Deployment

1. **Environment Configuration**:
   - Update database credentials for production
   - Configure proper logging levels
   - Set up SSL certificates

2. **Server Requirements**:
   - Java 11+ runtime
   - Tomcat 9.0+ or similar servlet container
   - MySQL 8.0+ database server
   - Minimum 2GB RAM, 10GB storage

3. **Security Considerations**:
   - Change default passwords
   - Configure firewall rules
   - Enable HTTPS
   - Regular security updates

## 🤝 Contributing

This project is developed as part of the SECJ 3303 Internet Programming course. Each team member is responsible for their assigned modules:

### Development Guidelines

1. **Code Style**: Follow Java naming conventions
2. **Documentation**: Comment complex logic
3. **Testing**: Test your modules thoroughly
4. **Integration**: Ensure modules work together
5. **UI Consistency**: Maintain consistent design across modules

## 📝 License

This project is developed for educational purposes as part of the SECJ 3303 Internet Programming course at Universiti Teknologi Malaysia (UTM).

## 📞 Support

For technical issues or questions:

- **Course**: SECJ 3303 Internet Programming
- **Semester**: 1, 2025/2026
- **Institution**: Faculty of Computing, UTM

## 🔄 Version History

- **v1.0.0** - Initial release with all 8 modules
- **v0.9.0** - Beta release for Phase 2 demo
- **v0.5.0** - Alpha release with basic functionality

## 🎯 Future Enhancements

- Real AI integration (OpenAI API)
- Mobile application
- Advanced analytics dashboard
- Integration with university systems
- Multi-language support expansion
- Offline functionality

---

**MENTRA Team** - Promoting mental health awareness and support for university students through technology.