# Database Schema Design

## 1. Mục tiêu  
Mô tả cấu trúc cơ sở dữ liệu cho dự án **Java Database Capstone**: quản lý bệnh nhân, bác sĩ, cuộc hẹn, chuyên khoa, và báo cáo.  

## 2. Bảng (Entities)  
| Bảng | Mô tả |
|------|--------|
| **Patient** | Lưu thông tin bệnh nhân |
| **Doctor** | Lưu thông tin bác sĩ |
| **Specialty** | Lưu các chuyên khoa |
| **Appointment** | Lưu lịch hẹn giữa bệnh nhân và bác sĩ |
| **Report** | Lưu thông tin báo cáo như bác sĩ có nhiều bệnh nhân nhất theo tháng/năm |

## 3. Cấu trúc bảng chi tiết  
### Patient  
```sql
CREATE TABLE Patient (
    PatientID INT PRIMARY KEY AUTO_INCREMENT,
    FirstName VARCHAR(100) NOT NULL,
    LastName VARCHAR(100) NOT NULL,
    DateOfBirth DATE,
    Gender CHAR(1),
    Email VARCHAR(255),
    Phone VARCHAR(20),
    CreatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE Doctor (
    DoctorID INT PRIMARY KEY AUTO_INCREMENT,
    FirstName VARCHAR(100) NOT NULL,
    LastName VARCHAR(100) NOT NULL,
    SpecialtyID INT NOT NULL,
    Email VARCHAR(255),
    Phone VARCHAR(20),
    CreatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (SpecialtyID) REFERENCES Specialty(SpecialtyID)
);

CREATE TABLE Specialty (
    SpecialtyID INT PRIMARY KEY AUTO_INCREMENT,
    Name VARCHAR(100) NOT NULL UNIQUE,
    Description TEXT
);

CREATE TABLE Appointment (
    AppointmentID INT PRIMARY KEY AUTO_INCREMENT,
    PatientID INT NOT NULL,
    DoctorID INT NOT NULL,
    AppointmentDate DATE NOT NULL,
    AppointmentTime TIME NOT NULL,
    Status VARCHAR(50),
    CreatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (PatientID) REFERENCES Patient(PatientID),
    FOREIGN KEY (DoctorID) REFERENCES Doctor(DoctorID)
);

CREATE TABLE Report (
    ReportID INT PRIMARY KEY AUTO_INCREMENT,
    DoctorID INT NOT NULL,
    Period VARCHAR(50),  -- e.g., '2025‑11' for month, '2025' for year
    Metric VARCHAR(100),
    Value INT,
    GeneratedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (DoctorID) REFERENCES Doctor(DoctorID)
);

erDiagram
    PATIENT ||--o{ APPOINTMENT : books
    DOCTOR  ||--o{ APPOINTMENT : conducts
    DOCTOR  }|--|| SPECIALTY : has
    DOCTOR  ||--o{ REPORT : generates

    PATIENT {
        int PatientID
        varchar FirstName
        varchar LastName
        date DateOfBirth
        char Gender
        varchar Email
        varchar Phone
    }

    DOCTOR {
        int DoctorID
        varchar FirstName
        varchar LastName
        int SpecialtyID
        varchar Email
        varchar Phone
    }

    SPECIALTY {
        int SpecialtyID
        varchar Name
        text Description
    }

    APPOINTMENT {
        int AppointmentID
        int PatientID
        int DoctorID
        date AppointmentDate
        time AppointmentTime
        varchar Status
    }

    REPORT {
        int ReportID
        int DoctorID
        varchar Period
        varchar Metric
        int Value
    }