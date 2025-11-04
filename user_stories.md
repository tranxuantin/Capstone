# User Stories for Java Database Capstone Project

## Epic 1: Admin Management
**Role:** Admin  
**Goal:** Manage the system and user accounts

### User Story 1
**As an** Admin  
**I want to** log in to the system securely  
**So that** I can access administrative functions  

- **Acceptance Criteria:**  
  - Admin can log in with valid credentials  
  - Invalid credentials show an error message  
  - Session is created upon successful login  
- **Priority:** High  
- **Story Points:** 3

### User Story 2
**As an** Admin  
**I want to** view a list of all doctors  
**So that** I can manage doctor information  

- **Acceptance Criteria:**  
  - Admin can see a list with doctor names, emails, specialties  
  - Pagination or filtering is available if needed  
- **Priority:** Medium  
- **Story Points:** 2

### User Story 3
**As an** Admin  
**I want to** search for doctors by specialty or name  
**So that** I can quickly find and manage doctors  

- **Acceptance Criteria:**  
  - Search returns correct results based on input  
  - No results message is displayed if no match is found  
- **Priority:** Medium  
- **Story Points:** 2

### User Story 4
**As an** Admin  
**I want to** add a new doctor to the system  
**So that** new doctors can be registered and assigned appointments  

- **Acceptance Criteria:**  
  - Form captures name, email, phone, specialty, and password  
  - System validates input and shows errors for invalid entries  
  - Doctor is saved to the database upon successful submission  
- **Priority:** High  
- **Story Points:** 3

### User Story 5
**As an** Admin  
**I want to** update doctor information  
**So that** the doctor data remains accurate  

- **Acceptance Criteria:**  
  - Admin can edit doctor details  
  - Changes are validated and saved to the database  
  - Confirmation message is shown after update  
- **Priority:** Medium  
- **Story Points:** 2

### User Story 6
**As an** Admin  
**I want to** remove a doctor from the system  
**So that** inactive doctors no longer appear in scheduling  

- **Acceptance Criteria:**  
  - Admin can delete a doctor record  
  - System confirms deletion before action  
  - Deleted doctor is removed from the database  
- **Priority:** Medium  
- **Story Points:** 2

---

## Epic 2: Doctor Management
**Role:** Doctor  
**Goal:** Manage personal information and appointments

### User Story 7
**As a** Doctor  
**I want to** log in to the system securely  
**So that** I can access my schedule and profile  

- **Acceptance Criteria:**  
  - Doctor can log in with email and password  
  - Invalid credentials display an error message  
  - Token/session is generated upon login  
- **Priority:** High  
- **Story Points:** 3

### User Story 8
**As a** Doctor  
**I want to** view my appointments for a given date  
**So that** I can manage my schedule  

- **Acceptance Criteria:**  
  - Doctor can select a date and view appointments  
  - Appointments include patient name, time, and status  
  - Past appointments are distinguishable from upcoming  
- **Priority:** High  
- **Story Points:** 3

### User Story 9
**As a** Doctor  
**I want to** update my availability  
**So that** patients can book appointments only when I am free  

- **Acceptance Criteria:**  
  - Doctor can mark time slots as available or unavailable  
  - Availability changes are saved and reflected for patients  
  - System prevents double-booking  
- **Priority:** High  
- **Story Points:** 3

---

## Epic 3: Patient Management
**Role:** Patient  
**Goal:** Manage personal appointments and information

### User Story 10
**As a** Patient  
**I want to** view available doctors and their schedules  
**So that** I can book appointments easily  

- **Acceptance Criteria:**  
  - Patient can filter doctors by specialty or availability  
  - Available time slots are displayed clearly  
  - System prevents booking during unavailable slots  
- **Priority:** High  
- **Story Points:** 3

### User Story 11
**As a** Patient  
**I want to** book, view, and cancel appointments  
**So that** I can manage my medical visits conveniently  

- **Acceptance Criteria:**  
  - Patient can book appointments for available slots  
  - Patient can view upcoming and past appointments  
  - Patient can cancel appointments, with rules applied (e.g., 24h notice)  
- **Priority:** High  
- **Story Points:** 3
