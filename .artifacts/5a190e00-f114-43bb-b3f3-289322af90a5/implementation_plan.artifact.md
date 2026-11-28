# SangVie Blood Donation Management App - Implementation Plan

Complete implementation of the SangVie Android application for blood donation management in Tunisia, adhering to all requirements in the master prompt.

## Proposed Changes

### 1. Authentication & Role Navigation Module
- **[NEW]** `activity_login.xml`: Login screen for Donors, Hospitals, and Administrators.
- **[NEW]** `activity_register_donneur.xml`: Donor registration form (name, email, password, phone, city, blood group).
- **[NEW]** `activity_register_hopital.xml`: Hospital registration form (hospital name, email, password, phone, address, city, accreditation number, pending admin validation).
- **[NEW]** `LoginActivity.java`: Login controller handling Firebase Authentication and role checking.
- **[NEW]** `RegisterDonneurActivity.java`: Donor registration controller.
- **[NEW]** `RegisterHopitalActivity.java`: Hospital registration controller.

### 2. Dashboards & Core Modules
- **[NEW]** `DonneurDashboardActivity.java` & `activity_donneur_dashboard.xml`: Donor home showing blood requests, city/blood group filters, urgency levels, profile, donation history, and badge status.
- **[NEW]** `HopitalDashboardActivity.java` & `activity_hopital_dashboard.xml`: Hospital dashboard for managing blood requests, blood stock with minimum thresholds, and incoming donor appointment responses.
- **[NEW]** `AdminDashboardActivity.java` & `activity_admin_dashboard.xml`: Administrator panel for approving pending hospital accounts, managing users, and viewing donation statistics.

### 3. AI Blood Donation Assistant Module
- **[NEW]** `AiChatActivity.java` & `activity_ai_chat.xml`: AI chat assistant interface for blood donation questions in French/Arabic/English with medical disclaimer, safety guardrails (no PI sharing), and RecyclerView message adapters.

## Verification Plan
- Automated unit tests for `BloodCompatibilityUtil` and `DonationEligibilityUtil`.
- Manual verification of login, registration, role redirection, and Firestore integration.
