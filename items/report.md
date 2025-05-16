# [G06 - DHMZT Lab] Report

The following is a report template to help your team successfully provide all the details necessary for your report in a structured and organised manner. Please give a straightforward and concise report that best demonstrates your project. Note that a good report will give a better impression of your project to the reviewers.

Note that you should have removed ALL TEMPLATE/INSTRUCTION textes in your submission (like the current sentence), otherwise it hampers the professionality in your documentation.

*Here are some tips to write a good report:*

* `Bullet points` are allowed and strongly encouraged for this report. Try to summarise and list the highlights of your project (rather than give long paragraphs).*

* *Try to create `diagrams` for parts that could greatly benefit from it.*

* *Try to make your report `well structured`, which is easier for the reviewers to capture the necessary information.*

*We give instructions enclosed in square brackets [...] and examples for each sections to demonstrate what are expected for your project report. Note that they only provide part of the skeleton and your description should be more content-rich. Quick references about markdown by [CommonMark](https://commonmark.org/help/)*

## Table of Contents

1. [Schedule of activities](#schedule-of-activities)
2. [Team Members and Roles](#team-members-and-roles)
2. [Summary of Individual Contributions](#summary-of-individual-contributions)
3. [Application Description](#application-description)
4. [Application UML](#application-uml)
5. [Code Design and Decisions](#code-design-and-decisions)
6. [Summary of Known Errors and Bugs](#summary-of-known-errors-and-bugs)
7. [Testing Summary](#testing-summary)
8. [Implemented Features](#implemented-features)
9. [Team Management](#team-management)
10. [Conflict Resolution Protocol](#conflict-resolution-protocol)

## Administrative

*Instruction: please place the CORRECT link to your firebase repository here (with comp21006442@gmail.com added as an Editor)*

- Firebase Repository Link: <[smart-patent-application-firebase-link](https://console.firebase.google.com/project/smart-patent-application/firestore/databases/-default-/data)>
   - Confirm: [X] I have already added comp21006442@gmail.com as a Editor to the Firebase project prior to due date.
- Two user accounts for markers' access are usable on the app's APK (do not change the username and password unless there are exceptional circumstances. Note that they are not real e-mail addresses in use):
   - Username: comp2100@anu.edu.au	Password: comp2100 [x]
   - Username: comp6442@anu.edu.au	Password: comp6442 [x]

## Team Members and Roles
The key area(s) of responsibilities for each member

| UID        |      Name       |                                                                                                                                                                                                Role |
|:-----------|:---------------:|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------:|
| [u7988619] |   [Wenyu DAI]   |                            [Project Manager overseeing the entire progress and app development, consolidating UML, data structure, Firebase data, Firebase connection, auto reject, meeting minute] |
| [u7900816] | [Jingwen ZHANG] |                                   [login function, FB-Auth, LLM integration, state design pattern, factory design pattern, DAO design pattern, preparing final report for the team, meeting minute] |
| [u7996236] |  [Tilun MENG]   |                                                                                [user profile, user data, UI initial design, data stream, auto reject, AVL tree, DAO design pattern, meeting minute] |
| [u7873868] |  [Zikang TANG]  |                                                    [search function including precise search function and fuzzy search function, data structure, data stream, AVL tree, UML design, meeting minute] |
| [u6285151] |   [Hannah HU]   | [patent page, UI initial design, UI consolidation and adjustment, UI orientation, toast function reporting error messages, DAO design pattern, preparing final report for the team, meeting minute] |



## Summary of Individual Contributions

Specific details of individual contribution of each member to the project.

Each team member is responsible for writing **their own subsection**.

A generic summary will not be acceptable and may result in a significant lose of marks.

*[Summarise the contributions made by each member to the project, e.g. code implementation, code design, UI design, report writing, etc.]*

*[Code Implementation. Which features did you implement? Which classes or methods was each member involved in? Provide an approximate proportion in pecentage of the contribution of each member to the whole code implementation, e.g. 30%.]*

*you should ALSO provide links to the specified classes and/or functions*
Note that the core criteria of contribution is based on `code contribution` (the technical developing of the App).

*Here is an example: (Note that you should remove the entire section (e.g. "others") if it is not applicable)*

1. **u7988619, Wenyu DAI**  I have 20% contribution, as follows: <br>
  - **Code Contribution in the final App**
    - Key author for: Feature **[DataFiles]**, Custom Feature **[FB-Persist]**, and Custom Feature **[Transaction-Approval] (co-author Tilun Meng)**
      - class MainActivity: [MainActivity.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/MainActivity.java?ref_type=heads)
      - class FirebaseService:  [FirebaseService.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/FirebaseService.java?ref_type=heads)
      - class LogInActivity: [LogInActivity.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/LogInActivity.java?ref_type=heads)
      - class PatentCardAdapter: [PatentCardAdapter.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentCardAdapter.java?ref_type=heads)
      - class PatentLogAdapter: [PatentLogAdapter.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentLogAdapter.java?ref_type=heads)
      - class PatentSearchService: [PatentSearchService.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentSearchService.java?ref_type=heads)
      - class UserPatentLog: [UserPatentLog.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserPatentLog.java?ref_type=heads)
      - class UserProfile: [UserProfile.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserProfile.java?ref_type=heads)
      - class UserSession: [UserSession.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserSession.java?ref_type=heads)
    - DAO Design Pattern 
      -  class UserDAO: [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java?ref_type=heads)
    - Any other contribution in the code, including UI and data files
      - python script for data preparation:
          - [prepare-patent-data.py](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/prepare-patent-data.py?ref_type=heads)
      - json files:
        - [user_data.json](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/user_data.json?ref_type=heads)
        - [patent_data.json](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/patent_data.json?ref_type=heads)
      - javascript scripts to push local data to firebase:
        - [import.js](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/import.js?ref_type=heads)
        - [importAuthData.js](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/importAuthData.js?ref_type=heads)
        - [import_inverse_index.js](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/import_inverse_index.js?ref_type=heads)
      - xml interfaces:
        - activity_applicant_profile: [activity_applicant_profile.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_applicant_profile.xml?ref_type=heads)
        - activity_applicant_patent_log: [activity_applicant_patent_log.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_applicant_patent_log.xml?ref_type=heads)
        - activity_main: [activity_main.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_main.xml?ref_type=heads)
        - activity_applicant_profile: [activity_applicant_profile.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_applicant_profile.xml?ref_type=heads)
        - activity_applicant_patent_log: [activity_applicant_patent_log.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_applicant_patent_log.xml?ref_type=heads)
        - activity_main: [activity_main.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_main.xml?ref_type=heads)<br><br>

  - **Code and App Design** 
    - [DAO design pattern, FB data structures, FB persistent data, JSON data preparation]
    - [UML design and consolidation and final determination, overseeing the UML and each team member's development and progress] <br><br>

  - **Others**: (only if significant and significantly different from an "average contribution") 
    - [Project management - overseeing development progress, allocation and adjusting tasks allocated to each team member]
    - [Chairing team meeting and preparing meeting minute]
    - [Overseeing each team member's branch and assessing each team member's merge request]
    - [FB data connection and data structure]
    - [MainActivity connecting to other pages]
    - [Git Lab management]
    - [Code review] <br><br>

2. **u7900816, Jingwen ZHANG**  I have 20% contribution, as follows: <br>
- **Code Contribution in the final App**
    - Key author for: Feature **[LogIn]**, Custom Feature **[FB-Auth]**, and Surprise feature **[LLM Integration]**
      - class MainActivity: [MainActivity.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/MainActivity.java?ref_type=heads)
      - class LogInActivity: [LogInActivity.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/LogInActivity.java?ref_type=heads)
      - class ApplicantState: [ApplicantState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/ApplicantState.java?ref_type=heads)
      - class ApproverState: [ApproverState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/ApproverState.java?ref_type=heads)
      - class GuestState: [GuestState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/GuestState.java?ref_type=heads)
      - class UserState: [UserState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserState.java?ref_type=heads)
      - class UserStateFactory: [UserStateFactory.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserStateFactory.java?ref_type=heads)
      - class UserSession: [UserSession.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserSession.java?ref_type=heads)
      - class AuthenticationService: [AuthenticationService.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/AuthenticationService.java?ref_type=heads)
      - class AI_Assistant: [AI_Assistant.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/AI_Assistant.java?ref_type=heads)
      - class BaseLLM: [BaseLLM.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/BaseLLM.java?ref_type=heads)
      - class LLMCallback: [LLMCallback.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/LLMCallback.java?ref_type=heads)
      - class GeminiLLM: [GeminiLLM.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/GeminiLLM.java?ref_type=heads)
      - class LLMFactory: [LLMFactory.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/LLMFactory.java?ref_type=heads)
      - class AuthenticationServiceTest: [AuthenticationServiceTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/androidTest/java/com/example/smartpatentapplication/AuthenticationServiceTest.java?ref_type=heads)
      - class LLMFactoryTest: [LLMFactoryTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/LLMFactoryTest.java?ref_type=heads)
      - class UserSessionTest: [UserSessionTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/UserSessionTest.java?ref_type=heads)
      - class UserStateFactoryTest: [UserStateFactoryTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/UserStateFactoryTest.java?ref_type=heads)
    - DAO Design Pattern
      -  class UserDAO: [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java?ref_type=heads)
    - State Design Pattern
      - class ApplicationState: [ApplicationState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/ApplicationState.java?ref_type=heads)
      - class ApproverState: [ApproverState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/ApproverState.java?ref_type=heads)
      - class GuestState: [GuestState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/GuestState.java?ref_type=heads)
      - class UserState: [UserState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserState.java?ref_type=heads)
      - class UserSession: [UserSession.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserSession.java?ref_type=heads)
    - Factory Design Pattern
      - class UserStateFactory: [UserStateFactory.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserStateFactory.java?ref_type=heads)
      - class LLMFactory: [LLMFactory.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/LLMFactory.java?ref_type=heads)
    - Any other contribution in the code, including UI and data files
      - class activity_log_in: [activity_log_in.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_log_in.xml?ref_type=heads)
      - class activity_main: [activity_main.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_main.xml?ref_type=heads)
      - class activity_ai_assistant: [ctivity_ai_assistant.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_ai_assistant.xml?ref_type=heads)
      - class activity_log_in: [activity_log_in.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_log_in.xml?ref_type=heads)
      - class activity_main: [activity_main.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_main.xml?ref_type=heads)
      - class activity_ai_assistant: [ctivity_ai_assistant.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_ai_assistant.xml?ref_type=heads)<br><br>

- **Code and App Design**
    - [Factory design pattern, FB-Auth, LLM Integration]
    - [Factory design pattern, State design pattern, DAO design pattern]
    - [UML initial design] <br><br>

- **Others**: (only if significant and significantly different from an "average contribution")
    - [Preparing meeting minute]
    - [Preparing final team report] 
    - [Preparing schedule of activities] <br><br>
  
3. **u7996236, Tilun MENG**  I have 20% contribution, as follows: <br>
- **Code Contribution in the final App**
    - Key author for: Feature **[LoadShowData]**, Feature **[DataStream]**, and Custom Feature **[Transaction-Approval] (co-author Wenyu Dai)**
        - class AVLNode: [AVLNode.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/AVLNode.java?ref_type=heads)
        - class AVLTree: [AVLTree.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/AVLTree.java?ref_type=heads)
        - class UserPatentLog: [UserPatentLog.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserPatentLog.java?ref_type=heads)
        - class UserProfile: [UserProfile.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserProfile.java?ref_type=heads)
        - class PatentLog: [PatentLog.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentLog.java?ref_type=heads)
        - class PatentLogAdapter: [PatentLogAdapter.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentLogAdapter.java?ref_type=heads)
        - class User: [User.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/User.java?ref_type=heads)
        - class UserDAO: [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java?ref_type=heads)
        - class UserRole: [UserRole.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserRole.java?ref_type=heads)
        - class Patent: [Patent.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/Patent.java?ref_type=heads)
        - class UserTest: [UserTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/UserTest.java?ref_type=heads)
        - class AVLTreeTest: [AVLTreeTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/AVLTreeTest.java?ref_type=heads)
        - class PeriodicExecutor: [PeriodicExecutor.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/PeriodicExecutor.java?ref_type=heads)
    - DAO Design Pattern
        -  class UserDAO: [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java?ref_type=heads)
    - Any other contribution in the code, including UI and data files
        - class activity_applicant_profile: [activity_applicant_profile.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_applicant_profile.xml?ref_type=heads)
        - class activity_applicant_patent_log: [activity_applicant_patent_log.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_applicant_patent_log.xml?ref_type=heads)
        - class activity_applicant_profile: [activity_applicant_profile.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_applicant_profile.xml?ref_type=heads)
        - class activity_applicant_patent_log: [activity_applicant_patent_log.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_applicant_patent_log.xml?ref_type=heads)
        - class item_patent_log: [item_patent_log.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/item_patent_log.xml?ref_type=heads)
        - build.gradle: [build.gradle.kts](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/build.gradle.kts?ref_type=heads)<br><br>

- **Code and App Design**
    - [FB data structures, FB persistent data]
    - [DAO design pattern]
    - [UML initial design] 
  
- **Others**: (only if significant and significantly different from an "average contribution")
    - [Preparing meeting minute] <br><br>

4. **u7873868, Zikang TANG**  I have 20% contribution, as follows: <br>
- **Code Contribution in the final App**
    - Key author for: Feature **[Search]**, Custom Feature **[Search-Invalid]**, and Custom Feature **[Search-Filter]**
        - class InvertedIndexAVLTree: [InvertedIndexAVLTree.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/InvertedIndexAVLTree.java?ref_type=heads)
        - class InvertedIndexLoader: [InvertedIndexLoader.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/InvertedIndexLoader.java?ref_type=heads)
        - class InvertedIndexSaver: [InvertedIndexSaver.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/InvertedIndexSaver.java?ref_type=heads)
        - class JsonPatentData: [JsonPatentData.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/JsonPatentData.java?ref_type=heads)
        - class ParsedQuery: [ParsedQuery.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/ParsedQuery.java?ref_type=heads)
        - class PatentCard: [PatentCard.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentCard.java?ref_type=heads)
        - class PatentCardAdapter: [PatentCardAdapter.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentCardAdapter.java?ref_type=heads)
        - class PatentDataLoader: [PatentDataLoader.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentDataLoader.java?ref_type=heads)
        - class PatentSearch: [PatentSearch.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentSearch.java?ref_type=heads)
        - class PatentSearchService: [PatentSearchService.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentSearchService.java?ref_type=heads)
        - class QueryTokenizer: [QueryTokenizer.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/QueryTokenizer.java?ref_type=heads)
        - class QueryParser: [QueryParser.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/QueryParser.java?ref_type=heads)
        - class SearchFilter: [SearchFilter.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/SearchFilter.java?ref_type=heads)
    - Any other contribution in the code, including UI and data files
        - class activity_patent_search_service: [activity_patent_search_service.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_patent_search_service.xml?ref_type=heads)
        - class item_patent_card: [item_patent_card.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/item_patent_card.xml?ref_type=heads)<br><br>

- **Code and App Design**
    - [FB data structures, FB persistent data]
    - [UML initial design] <br><br>

- **Others**: (only if significant and significantly different from an "average contribution")
    - [Preparing meeting minute] <br><br>

5. **u6285151, Hannah HU**  I have 20% contribution, as follows: <br>
- **Code Contribution in the final App**
    - Key author for: Feature **[UXUI]**, Feature **[UIFeedback]**, and Logics of Patent Detail page
        - class MainActivity: [MainActivity.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/MainActivity.java?ref_type=heads)
        - class Patent: [Patent.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/Patent.java?ref_type=heads)
        - class PatentActivity: [PatentActivity.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentActivity.java?ref_type=heads)
        - class PatentFormMode: [PatentFormMode.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentFormMode.java?ref_type=heads)
        - class PatentStatus: [JsonPatentData.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentStatus.java?ref_type=heads)
        - class User: [User.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/User.java?ref_type=heads)
        - class PatentTest: [PatentTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/PatentTest.java?ref_type=heads)
        - class UserDAO: [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java?ref_type=heads)
        - class PatentLogAdapter: [PatentLogAdapter.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentLogAdapter.java?ref_type=heads)
        - class PatentCardAdapter: [PatentCardAdapter.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentCardAdapter.java?ref_type=heads)
    - DAO Design Pattern
        -  class UserDAO: [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java?ref_type=heads)
    - Any other contribution in the code, including UI and data files
        - class activity_main: [activity_main.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_main.xml?ref_type=heads)
        - class activity_applicant_profile: [activity_applicant_profile.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_applicant_profile.xml?ref_type=heads)
        - class activity_applicant_patent_log: [activity_applicant_patent_log.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_applicant_patent_log.xml?ref_type=heads)
        - class activity_log_in: [activity_log_in.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_log_in.xml?ref_type=heads)
        - class activity_approver_view: [activity_approver_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_approver_view.xml?ref_type=heads)
        - class activity_editable_view: [activity_editable_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_editable_view.xml?ref_type=heads)
        - class activity_form_view: [activity_form_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_form_view.xml?ref_type=heads)
        - class activity_public_view: [activity_public_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_public_view.xml?ref_type=heads)
        - class activity_submitted_view: [activity_submitted_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_submitted_view.xml?ref_type=heads)
        - class activity_patent_search_service: [activity_patent_search_service.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_patent_search_service.xml?ref_type=heads)
        - class activity_main: [activity_main.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_main.xml?ref_type=heads)
        - class activity_applicant_profile: [activity_applicant_profile.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_applicant_profile.xml?ref_type=heads)
        - class activity_applicant_patent_log: [activity_applicant_patent_log.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_applicant_patent_log.xml?ref_type=heads)
        - class activity_log_in: [activity_log_in.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_log_in.xml?ref_type=heads)
        - class activity_approver_view: [activity_approver_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_approver_view.xml?ref_type=heads)
        - class activity_editable_view: [activity_editable_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_editable_view.xml?ref_type=heads)
        - class activity_form_view: [activity_form_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_form_view.xml?ref_type=heads)
        - class activity_public_view: [activity_public_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_public_view.xml?ref_type=heads)
        - class activity_submitted_view: [activity_submitted_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_submitted_view.xml?ref_type=heads)
        - class activity_patent_search_service: [activity_patent_search_service.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_patent_search_service.xml?ref_type=heads)
        - build.gradle: [build.gradle.kts](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/build.gradle.kts?ref_type=heads)
        <br><br>

- **Code and App Design**
    - [FB data structures, FB persistent data]
    - [DAO design pattern]
    - [UML initial design] <br><br>

- **Others**: (only if significant and significantly different from an "average contribution")
    - [Preparing meeting minute]
    - [Chairing team meeting]
    - [Preparing final team report]
    - [Preparing schedule of activities]<br><br>

## Application Description

*[What is your application, what does it do? Include photos or diagrams if necessary]*

Smart Patent Application is an all-in-one Android platform designed to help users to search, register, and manage patents efficiently. 

**In our application, we have three user roles: Guest, Applicant, and Approver. We set comp2100@anu.edu.au as an applicant, and comp6442@anu.edu.au as an approver.**

The app offers the following key features:

Patent Search: All users can perform keyword-based and filterable patent searches using an intelligent inverted index structure for fast and relevant results.

AI Assistant: All users can ask AI assistant some question about patents.

Patent Registration: Applicants (such as lawyers and general users) can submit new patent applications through a guided form.

Patent Management: Applicants can view or withdraw their submitted patent applications. Approvers can approve or reject applicants' requests.

Login-Based Access Control: Sensitive features like registering patent and managing patent are only available after secure login, while patent search is available to anyone including guest users.

This app is ideal for government such as IP Australia to enhance efficiency in terms of managing and overseeing patent registration and management, and for individuals and professionals who want to streamline their patent-related tasks with a smart, structured, and role-aware interface.

![Final UI_1.png](media/_examples/Final%20UI_1.png)
![Final UI_2.png](media/_examples/Final%20UI_2.png)

### Problem Statement
The purpose of the Smart Patent Application is to enhance the efficiency, transparency, and accessibility of the government’s patent registration and management process. By providing a digital platform that streamlines patent search, submission, and monitoring, the application reduces administrative burdens, shortens processing times, and minimizes errors associated with manual systems.

This system not only empowers inventors with a more convenient way to interact with the patent system, but also strengthens public trust in government services. Through smart design and user role differentiation, the app supports better communication, faster decision-making, and improved data integrity — ultimately contributing to a more responsive and service-oriented public administration.

By modernizing intellectual property workflows, the application serves the dual purpose of advancing national innovation capabilities and delivering tangible benefits to citizens, aligning with broader goals of digital government transformation and public good.

### Application Use Cases and/or Examples

*[Provide use cases and examples of people using your application. Who are the target users of your application? How do the users use your application?]*

Targets Users including general public users and government approvers

* General public users can search for and view existing patents and asking AI assistant without logging in.
* This is to allow general public users to check if similar ideas have been patented, conduct research, or browse recent innovations.
* Signed up users can submit and manage their own patent applications.
* This is to allow signed up users to register new patents and manage submitted applications, including withdrawing them if needed.
* Approvers such as staff from IP Australia can review submitted patent applications and make approval or rejection decisions based on criteria.

**Use Case 1**: Search for an existing patent.
Target User: General user (no login required)
Scenario: The target user wants to verify whether a patent already exists for a certain idea or technology.
1. Open the app and access the search bar on the homepage.
2. Enter a keyword.
3. Browse the list of matching patents and view their details.
4. Outcome: The user gains information on existing patents and avoids duplicate submissions.

**Use Case 2**: Ask AI assistant questions about patents.
Target User: General user (no login required)
Scenario: The target user wants to ask AI assistant questions about patents.
1. Open the app and access the AI Assistant bar on the homepage.
2. Type a question or click the preset questions,and then click on "ASK". 
3. Outcome: The user gains the answer form AI.

**Use Case 3**: Register a new patent
Target User: signed up user (login required)
Scenario: The target user wants to submit a new patent application.
1. Signed up user logging into their account.
2. Navigate to the “Register Patent” page.
3. Fill in the required details (title etc).
4. Click “Submit” to submit the application request.
5. Outcome: The patent application is submitted and enters the review queue for approval.

**Use Case 4**: Withdraw a submitted patent application
Target User: signed up user (login required)
Scenario: The target user wants to withdraw a submitted patent application that is no longer needed or was submitted by mistake.
1. Signed up user logging into their account.
2. Navigate to the “Profile” page.
3. Access the list of submitted patents.
4. Select the patent to withdraw.
5. Click the “Withdraw” button.
6. Outcome: The application status is updated to “Withdrawn” and it will not proceed to review.

**Use Case 5**: Approve or reject patent applications
Target User: approver
Scenario: The approver wants to review and assess submitted patent applications.
1. Approver logging into their account.
2. Navigate to the “Profile” page.
3. Access the list of submitted patents for assessment decisions.
4. Select the patent application to review.
5. Click the “Approve” or "Reject" button.
6. Outcome: The application's status is updated and the applicant is notified of the decision.
<hr> 

### Application UML

![ClassDiagramExample](media/_examples/UML-v3.0.png) <br>

<hr>

## Code Design and Decisions

This is an important section of your report and should include all technical decisions made. Well-written justifications will increase your marks for both the report as well as for the relevant parts (e.g., data structure). This includes, for example,

- Details about the parser (describe the formal grammar and language used)

- Decisions made (e.g., explain why you chose one or another data structure, why you used a specific data model, etc.)

- Details about the design patterns used (where in the code, justification of the choice, etc)

*Please give clear and concise descriptions for each subsections of this part. It would be better to list all the concrete items for each subsection and give no more than `5` concise, crucial reasons of your design.

<hr>

### Data Structures

*[What data structures did your team utilise? Where and why?]*

Here is a partial (short) example for the subsection `Data Structures`:

*I used the following data structures in my project:*

1. **AVL Tree**
    * **Objective**: Efficiently store and manage Patent objects based on their submission date, enabling quick insertion, balancing, and ordered retrieval.
    * **Code Locations**:
        * Defined in [`AVLTree.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/AVLTree.java#L9-165)
        * Core logic implemented in: [`public AVLNode insert(AVLNode node, Patent p)`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/AVLTree.java?ref_type=heads) to insert patents while maintaining AVL balance and [`public List<Patent> inOrder()`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/AVLTree.java?ref_type=heads) to retrieve patents in sorted order.
    * **Reasons**:
        * Maintains performance over time: unlike lists or basic trees, as AVL tree self-balances, this would avoid degradation in performance.
        * Enables sorted traversal without needing extra sorting steps.
        * Modular design: this design can be integrated with other modules like InvertedIndexAVLTree for hybrid search strategies.

1. **Inverted Index AVL Tree**
    * **Objective**: Used for storing keywords and their corresponding patent IDs to support fast keyword search and boolean queries.
    * **Code Locations**:
        * Defined in [`InvertedIndexAVLTree.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/InvertedIndexAVLTree.java#L9-165)
        * Logic implemented in methods like [`insertToken(String token, String id)`](url) and [`search(List<String> tokens)`](url)
    * **Reasons**:
        * Maintains balanced tree structure with O(log n) complexity for insertions and lookups even as data grows
        * More suitable than hash structures for ordered traversal, enabling features like autocomplete and range queries
        * Easily extendable for fuzzy search and typo tolerance (e.g., using Levenshtein distance)


<hr>

### Design Patterns
*[What design patterns did your team utilise? Where and why?]*

<!-- 1. *xxx Pattern*
   * *Objective: used for storing xxxx for xxx feature.*
   * *Code Locations: defined in [Class X, methods Z, Y](https://gitlab.cecs.anu.edu.au/comp2100/group-project/ga-23s2/-/blob/main/items/media/_examples/Dummy.java#L22-43) and [class AnotherClass, lines l1-l2](url); processed using [dataStructureHandlerMethod](url) and ...
   * *Reasons:*
      * ... -->

1. *Factory Design Pattern - User State*
    * *Objective: used to create different types of UserState objects in the app*
    * *Code Locations: defined in [Class UserStateFactory](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserStateFactory.java), [Class UserState](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserState.java), [Class GuestState](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/GuestState.java), [Class ApplicantState](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/ApplicantState.java), and [Class ApproverState](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/ApproverState.java)*
    * *Reasons:*
      * When calling the UserStateFactory.createUserState() method, the caller does not need to be concerned with the internal logic used to evaluate the user's role or login status. 
      * This abstraction effectively achieves two key design goals: encapsulating internal logic and maintaining clear separation of responsibilities based on user roles.
2. *Factory Design Pattern - AI Assistant*
    * *Objective: used to connect different LLMs to the app*
    * *Code Locations: defined in [Class LLMFactory](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/LLMFactory.java), [Class BaseLLM](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/BaseLLM.java), [Class GeminiLLM](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/GeminiLLM.java)*
    * *Reasons:*
        * This design enables scalability and makes it easier to integrate other LLMs into the app in the future.
3. *State Design Pattern*
    * *Objective: used to create different states of user and determines which activities the user can do in different states(login or logout? guest or applicant or approver?)*
    * *Code Locations: defined in [Class UserState](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserState.java), [Class GuestState](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/GuestState.java), [Class ApplicantState](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/ApplicantState.java), and [Class ApproverState](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/ApproverState.java)*
    * *Reasons:*
      * This cleanly separates role-based behavior from UI logic. 
      * It also simplifies state transitions, avoids conditional complexity, and makes it easy to extend the system with new user roles.
4. *DAO Design Pattern - UserDAO*
    * *Objective: responsible for abstracting and encapsulating all access to user-related data stored in the database*
    * *Code Locations: defined in [Class UserDAO](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java)*
    * *Reasons:*
      * Data can be accessed indirectly through the UserDAO.
      * This improves maintainability, enables easier testing, and allows changes to the data layer without affecting higher-level components.
5. *DAO Design Pattern - FirebasePatentDAO*
   * *Objective: responsible for abstracting and encapsulating all access to patent-related information in database*
   * *Code Locations: defined in [Class FirebasePatentDAO](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/FirebasePatentDAO.java)*
   * *Reasons:*
       * Data can be accessed indirectly through the FirebasePatentDAO.
       * This improves maintainability, enables easier testing, and allows changes to the data layer without affecting higher-level components.
6. *Singleton Design Pattern*
    * *Objective: ensures that only one user is logged into the application at any given time*
    * *Code Locations: defined in [Class UserSession](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserSession.java)*
    * *Reasons:*
      * This enhances maintainability, enforces single-user access, and prevents potential data inconsistencies.


<hr>

### Parser

### <u>Grammar(s)</u>
*[How do you design the grammar? What are the advantages of your designs?]*
*If there are several grammars, list them all under this section and what they relate to.*

Production Rules:
```
    <query>       ::= <tokens>
    <tokens>      ::= <token> <tokens> | <token>
    <token>       ::= <keyword> | <year> | <range> | <preposition> | "-"
    <keyword>     ::= any alphanumeric word not in stop words
    <year>        ::= 4-digit number
    <range>       ::= <year> "-" <year>
    <preposition> ::= "before" | "after" | "from" | "to" | "since" | "until"
```

### <u>Tokenizers and Parsers</u>

*[Where do you use tokenisers and parsers? How are they built? What are the advantages of the designs?]*

Our query processing pipeline consists of two key components:

### Tokenizer

Implemented in the `QueryTokenizer` class:

- Cleans the input string by removing punctuation and converting all characters to lowercase.
- Splits the sanitized input into individual tokens based on whitespace.
- Ensures that noisy characters and case sensitivity do not interfere with downstream processing.

**Example:**  
Input: `"AI patent from 2015 to 2020!"`  
Output tokens: `["ai", "patent", "from", "2015", "to", "2020"]`

### Parser

Implemented in the `QueryParser` class:

- Uses the token list to identify keywords and infer temporal constraints (e.g., "from 2015", "before 2020").
- Handles year ranges explicitly (e.g., "2015-2020") and applies contextual logic for prepositions.
- Filters out non-informative words based on a predefined skip-word list.

**Advantages:**

- Decoupling tokenization and parsing improves modularity and clarity.
- Robust to a variety of input formats and partially incorrect grammar.
- Enhances usability by allowing flexible, natural phrasing of search queries.

<hr>

### Others

*[What other design decisions have you made which you feel are relevant? Feel free to separate these into their own subheadings.]*

<br>
<hr>

## Implemented Features
*[What features have you implemented? where, how, and why?]* <br>
*List all features you have completed in their separate categories with their featureId. THe features must be one of the basic/custom features, or an approved feature from Voice Four Feature.*

### Basic Features
1. [LogIn]. The app must support user login functionality using existing credentials.  (easy)
   * **Code**: [LogInActivity.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/LogInActivity.java?ref_type=heads)
   * **Description of feature:** Users can log in by using correct username and password. <br>
   * **Description of your implementation:** 
        * Uses Firebase Authentication to verify the user's email and password
        * Upon successful authentication, retrieves user information via a custom `AuthenticationService` and manages login state through `UserSession`
        * Navigates to the main interface (MainActivity) upon successful login; otherwise, displays an error message
   <br>

2. [DataFiles]. Prepared data for users and 2700+ historical patent list, and upload them to firebase. (easy)
   * **Code to the Data File:** 
     * [user_data.json](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/user_data.json?ref_type=heads)
     * [patent_data.json](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/patent_data.json?ref_type=heads)
     * [prepare-patent-data.py](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/prepare-patent-data.py?ref_type=heads)
     * [import.js](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/import.js?ref_type=heads)
     * [importAuthData.js](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/importAuthData.js?ref_type=heads)
     * [import_inverse_index.js](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/import_inverse_index.js?ref_type=heads)
   * **Link to the Firebase repo:** [Firebase_Repo](https://console.firebase.google.com/project/smart-patent-application/firestore/databases/-default-/data/)
   * **Description of your implementation:**
     * The raw data was from 2019.csv on [taggle dataset](https://www.kaggle.com/datasets/aryansingh0909/indian-patent-dataset).
     * Cleaned the raw data by: 
       * Removed useless columns in our app, 
       * Deleted rows including non-English characters, 
       * Changed column names to align with our app
     * Generate patent_data.json by:
       * Randomly pick 2700 rows of data.
       * Assign an Application Number to each row based on the Application Date. Since the original CSV file only contains dates without specific times, I generate a random time for each entry and combine it with the date to create an Application Number.
       * Remove duplicated Application Numbers as it should be the primary key of the table and does not allow duplication.
     * Uploaded json file to Firebase using JavaScript files listed above.

3. [LoadShowData] After loading user data from Firebase, bind the patent according to the username and display it on the UI when appropriate. (easy)
    * **Code to the Data File:**
        * [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java?ref_type=heads)
        * [UserSession.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserSession.java?ref_type=heads)
        * [UserProfile.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserProfile.java?ref_type=heads)
        * [UserPatentLog.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserPatentLog.java?ref_type=heads)
        * [PatentLogAdapter.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentLogAdapter.java?ref_type=heads)
   * **Description of feature:**
        * Users can click buttons to view their own information, submitted (applicants) or pending patents (approver), and select patents
   * **Description of your implementation:**
        * First, the user data and the user's patent data are read out and written into the UserSession through UserDao, and then passed into the page generated by the UserProfile.
        * PatentLogAdapter binds the patent box to PatentLog, so that it can read and display the patent data stored in the UserSession (in the form of AVL tree) when called.
     
4. [DataStream] Automatic update of personal patent page (or patent approval page) and data flow simulation for approver. (medium)
    * **Code to the Data File:**
        * [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java?ref_type=heads)
        * [UserSession.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserSession.java?ref_type=heads)
        * [PeriodicExecutor.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PeriodicExecutor.java?ref_type=heads)
        * [UserPatentLog.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserPatentLog.java?ref_type=heads)
        * [PatentLogAdapter.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentLogAdapter.java?ref_type=heads)
      * **Description of feature:**
      * When users open their personal patent pages, they can be automatically updated; in addition, they can participate in the simulated data flow during the approval process.
      * **Description of your implementation:**
      * To implement automatic updates, the Handler starts a **3-minute** timed task in onResume() to execute refreshPatentList(). After the task is completed, it schedules itself again and removes the task in onPause().
      * In order to realize data flow simulation, the PeriodicExecutor class is activated after login to continuously add fake pending patents for the approver.

5. [Search]. The app supports user queries to search for patents using keywords and temporal expressions. Queries are interpreted via a formal grammar using a tokenizer and parser to extract keywords and year constraints. (medium)
   * **Code:**
       - `QueryTokenizer.java`: `tokenize()`
       - `QueryParser.java`: `parse()`
       - `ParsedQuery.java`: data structure for parsed output
       - `PatentSearch.java`: `searchForIds()`
       - `PatentSearchService.java`: main logic in `onCreate()` and `searchButton.setOnClickListener`
   * **Description of feature:**  
     Users can input queries like `"AI patents from 2015 to 2020"` or `"blockchain before 2018"` to retrieve relevant patent entries.
   * **Description of your implementation:**  
     The input is first tokenized by `QueryTokenizer` to remove punctuation and normalize casing. Then `QueryParser` interprets the tokens using a custom CFG grammar to extract meaningful keywords and optional year constraints. The `PatentSearch` class retrieves matching patent IDs using an `InvertedIndexAVLTree`, and the results are displayed in a `RecyclerView` in the UI via `PatentSearchService`.


6. [UXUI]. The app maintains a consistent design language throughout, including colors, fonts, and UI element styles, to provide a cohesive user experience. The app handles orientation changes (portrait to landscape and vice versa) gracefully, ensuring that the layout adjusts appropriately.
    - class activity_main: [activity_main.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_main.xml?ref_type=heads)
    - class activity_applicant_profile: [activity_applicant_profile.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_applicant_profile.xml?ref_type=heads)
    - class activity_applicant_patent_log: [activity_applicant_patent_log.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_applicant_patent_log.xml?ref_type=heads)
    - class activity_log_in: [activity_log_in.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_log_in.xml?ref_type=heads)
    - class activity_approver_view: [activity_approver_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_approver_view.xml?ref_type=heads)
   - class activity_editable_view: [activity_editable_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_editable_view.xml?ref_type=heads)
   - class activity_form_view: [activity_form_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_form_view.xml?ref_type=heads)
   - class activity_public_view: [activity_public_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_public_view.xml?ref_type=heads)
   - class activity_submitted_view: [activity_submitted_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_submitted_view.xml?ref_type=heads)
   - class activity_patent_search_service: [activity_patent_search_service.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_patent_search_service.xml?ref_type=heads)
   - class activity_ai_assistant: [ctivity_ai_assistant.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout/activity_ai_assistant.xml?ref_type=heads)
   - class activity_main: [activity_main.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_main.xml?ref_type=heads)
   - class activity_applicant_profile: [activity_applicant_profile.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_applicant_profile.xml?ref_type=heads)
   - class activity_applicant_patent_log: [activity_applicant_patent_log.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_applicant_patent_log.xml?ref_type=heads)
   - class activity_log_in: [activity_log_in.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_log_in.xml?ref_type=heads)
   - class activity_approver_view: [activity_approver_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_approver_view.xml?ref_type=heads)
   - class activity_editable_view: [activity_editable_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_editable_view.xml?ref_type=heads)
   - class activity_form_view: [activity_form_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_form_view.xml?ref_type=heads)
   - class activity_public_view: [activity_public_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_public_view.xml?ref_type=heads)
   - class activity_submitted_view: [activity_submitted_view.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_submitted_view.xml?ref_type=heads)
   - class activity_patent_search_service: [activity_patent_search_service.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_patent_search_service.xml?ref_type=heads)
   - class activity_ai_assistant: [ctivity_ai_assistant.xml](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/res/layout-land/activity_ai_assistant.xml?ref_type=heads)
  * Description of feature: The app maintains a consistent design language, including font sizes, color scheme, and element spacing across different user modes (such as editable, submitted, approver, public of patent page views). It also handles orientation changes (portrait/landscape) gracefully, preserving layout structure and user inputs.<br>
  * Description of your implementation: The use of ConstraintLayout ensures adaptive alignment of components, maintaining structure when screen orientation changes. For example, The app uses a shared XML layout (activity_patent_form_view.xml) with distinct ConstraintLayout sections for each user mode. Each layout section is controlled by showOnly(PatentFormMode mode) in Java code, ensuring only the active view is visible while others are hidden. <br>

7. [UIFeedback].The UI provides clear and informative feedback for user actions, including error messages to guide users effectively.
   * Description of feature: The UI provides users with clear feedback for every action. When users attempt invalid actions (such as submitting an empty title or withdrawing without permission), the app provides appropriate error messages using Toast. <br>
   * Description of your implementation: In setupEditableView(), a Toast.makeText is used to prompt the user if the patent title is empty. After successful actions (such as submit, approve, reject, withdraw), visual feedback is immediately given. The feedback ensures users understand the app’s state transitions and constraints without ambiguity. <br>


### Custom Features
**Feature Category: Firebase Integration** <br>
1. [FB-Auth] The app must use Firebase to implement user authentication and authorisation (easy)
   * **Code:** [LogInActivity.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/LogInActivity.java?ref_type=heads)
   * **Description of your implementation:**
     * **Initialize the Authentication Instance**: In the `onCreate` method, the `FirebaseAuth` object is obtained via `FirebaseAuth.getInstance()`
     * **Perform Login Operation**:
         * When the login button is clicked, the system reads the input username (email) and password.
         * It then calls `auth.signInWithEmailAndPassword(username, password)` to perform an asynchronous login with Firebase.
         * The result is handled via `addOnCompleteListener(...)`:
             * If authentication succeeds, `AuthenticationService.authenticate()` is called to fetch detailed user data.
             * If authentication fails, an error message ("Authentication failed.") is displayed to the user.

2. [FB-Persist] The app must use Firebase to persist all data utilised within the app. (easy)
    * **Code to the Data File:**
      * [user_data.json](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/user_data.json?ref_type=heads)
      * [patent_data.json](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/patent_data.json?ref_type=heads)
      * [invertedindexavltree.json](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/invertedindexavltree.json?ref_type=heads)
      * [prepare-patent-data.py](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/prepare-patent-data.py?ref_type=heads)
      * [import.js](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/import.js?ref_type=heads)
      * [importAuthData.js](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/importAuthData.js?ref_type=heads)
      * [import_inverse_index.js](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/firebase/import_inverse_index.js?ref_type=heads)
    * **Link to the Firebase repo:** [Firebase_Repo](https://console.firebase.google.com/project/smart-patent-application/firestore/databases/-default-/data/)
    * **Description of your implementation:**
        * Uploaded all local json files to Firebase using JavaScript files listed above.
        * Moved all the local json files from the smart_patent_project/ folder to item/ folder as a record. We do not read these data files anymore, we keep them as a record.

**Feature Category: Search-related features** <br>
3. [Search-Invalid]. The system handles partially invalid or misspelled search terms by suggesting corrections and attempting to return meaningful results. (medium)
   * **Code:**
       - `PatentSearch.java`: `suggestCorrections()`, `findClosestToken()`, `levenshteinDistance()`
       - `PatentSearchService.java`: fallback logic inside `searchButton.setOnClickListener`
   * **Description of your implementation:**  
       - When no exact matches are found, the system computes Levenshtein distance between each query token and known indexed keywords. If similar words are found (distance ≤ 2), a suggested corrected query is shown to the user via `Toast`, improving usability in cases of typos or partial queries.

4. [Search-Filter]. The app allows users to filter search results by start year and sort results by either time or relevance using UI controls. (easy)
   * **Code:**
       - `SearchFilter.java`: `setYears()`, `matches()`
       - `PatentSearchService.java`: UI filter logic using Spinner for year and sorting options
   * **Description of your implementation:**  
       - Users can choose a start year from a `Spinner` and the app will filter patents approved from that year up to the current year. Filtering is applied by `SearchFilter.matches()`. A second `Spinner` enables sorting either "bytime" (descending approval date) or "byrelevance" (based on keyword frequency using a priority queue). After you choose the year filter and the priority filter, you need to push the search button again to get the newest results. If you don't choose the two filter, we assume the results are of all time and listed by relevance. 

**Feature Category: Resource Management** <br>
5. [Transaction-Approval]. Transaction approval. Transactions may require approval from a user. Your app may implement an approval mechanism where a user receives a notification to confirm or approve the transaction after a booking or a transaction is made. If the transfer is rejected or not approved for a long time (e.g., not approved within 24 hours), then the resource must be transferred back. (hard)
   * **Code:**
        - Updated `filterPatentsByUserFromFirebase()` in [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java?ref_type=heads)
   * **Description of your implementation:**
       - Our app includes three user roles: **guest**, **applicant**, and **approver**.  
         The approval/rejection feature already exists. In this task, we focused on adding **auto-rejection**.
       - On the user profile page:
           - When an **applicant** clicks `History Patent Log`, or
           - When an **approver** clicks `Pending Approvals`,  
             the app calls the method `filterPatentsByUserFromFirebase()` to fetch the user's patent data from Firebase.
       - What users see:
           - **Applicants** see all of their past applications.
           - **Approvers** see all patents pending their approval.  
             (In our setup, the only approver is `comp6442@anu.edu.au`)
       - In the `filterPatentsByUserFromFirebase()` method:
           - The app checks if a patent was submitted more than **15 minutes ago**.
           - If so, the status of that patent is set to `Rejected`, and this update is saved to Firebase.
       - We set the **auto-rejection time limit to 15 minutes** to make testing easier.

<hr>

### Surprise Feature

*Instructions:*

(1)To ensure the LLM (Large Language Model) module is modular and easily replaceable, we adopted the **Factory Design Pattern**. This pattern provides a centralized method (`LLMFactory.createLLM(context, type)`) to instantiate different implementations of the `BaseLLM` interface, such as `GeminiLLM` or other future models (e.g., OpenAI, HuggingFace). The Factory Pattern decouples the instantiation logic from the rest of the system, enabling developers to add or switch LLM providers without modifying the core application logic. By encapsulating model creation, we achieve flexibility, scalability, and adherence to the Open/Closed Principle. This is particularly suitable for applications that may evolve to support multiple LLM backends or require runtime selection of AI services.

(2)For this patent-related Android application that integrates Gemini (a third-party LLM service) and handles user-submitted public data, we have selected the **Apache License 2.0**. 
Apache 2.0 is a permissive license that allows modification, redistribution, and commercial use of the software, while also containing explicit patent license terms. This is particularly important in patent-related areas, as it helps reduce legal risks associated with patented technologies and protects developers and users.
When using Gemini as an external LLM service, Apache 2.0 provides compatibility with proprietary APIs and avoids restrictive copyright requirements that differ from the GPL. It allows applications to interact with closed-source services without opening the entire code base, making it ideal for hybrid systems involving public APIs and sensitive user data.
Additionally, since the application processes user-submitted content (e.g., patent titles, abstracts), Apache's disclaimers and liability statements ensure that contributors are not legally responsible for user- or AI-generated results.

(3)One of the main ethical concerns regarding the use of large language models (LLMs) in patent applications is the risk of **misleading or inaccurate legal information**. Because LLMs like Gemini generate answers based on probabilistic patterns rather than verified legal expertise, users may interpret the generated text as legitimate legal advice. This could lead to inappropriate patent applications, misunderstandings about legal rights, or loss of intellectual property. According to the **IEEE Code of Ethics (Article 1)**, engineers must “promptly disclose factors that may cause public harm”—in this case, unverified AI-generated results. Developers have an ethical obligation to clearly communicate the limitations of LLMs and ensure that key decisions are not based solely on their results. Appropriate disclaimers, transparency, and user education are essential to mitigate this risk.

(4)Supplement on the implementation of API_URL:
In `LLMFactory`, `API_URL` is retrieved from `res/values/strings.xml using context.getString(R.string.api_url)`. This separates configuration from code, improving maintainability and enabling environment-specific changes without modifying source files. It also enhances security by avoiding hard-coded values and supports better project structure in Android development.
<br> <hr>


## Testing Summary

*[What features have you tested? What is your testing coverage?]*
*Please provide details (see rubrics) including some screenshots of your testing summary, showing the achieved testing coverage. Feel free to provide further details on your tests.*

<!-- *Here is an example:*

1. Tests for Search
   - Code: [TokenizerTest Class, entire file](https://gitlab.cecs.anu.edu.au/comp2100/group-project/ga-23s2/-/blob/main/items/media/_examples/Dummy.java) for the [Tokenizer Class, entire file](https://gitlab.cecs.anu.edu.au/comp2100/group-project/ga-23s2/-/blob/main/items/media/_examples/Dummy.java#L22-43)
   - *Number of test cases: ...*
   - *Code coverage: ...*
   - *Types of tests created and descriptions: ...* -->

1. Tests for Login
   - Code:
     - [AuthenticationServiceTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/androidTest/java/com/example/smartpatentapplication/AuthenticationServiceTest.java?ref_type=heads) for the [AuthenticationService.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/AuthenticationService.java?ref_type=heads)
     - [UserSessionTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/UserSessionTest.java?ref_type=heads) for the [ApproverState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/ApproverState.java?ref_type=heads),[UserState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserState.java?ref_type=heads),[GuestState.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/GuestState.java?ref_type=heads),[UserSession.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserSession.java?ref_type=heads)
     - [UserStateFactoryTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/UserStateFactoryTest.java?ref_type=heads) for the [UserStateFactory.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserStateFactory.java?ref_type=heads)
   - *Number of test cases: 15*
     - AuthenticationServiceTest: 1 
     - UserSessionTest: 3 
     - UserStateFactoryTest: 6
     - UI Testing:5
   - *Code coverage: 100%*
   - *Types of tests created and descriptions:*
     - Unit Tests: Each class’s functionality is verified through isolated and well-structured test methods to ensure correctness.
     - Asynchronous Callback Testing: `AuthenticationServiceTest` uses a `CountDownLatch` to synchronize the asynchronous callback and validate that user data is retrieved correctly.
     - Role-based Behavioral Tests: `UserSessionTest` simulates different user roles—applicant, approver, and guest—to verify logical behavior for request, withdraw, approve, and reject operations.
     - Factory Pattern Testing: `UserStateFactoryTest` validates whether the factory method correctly returns the corresponding state class (`GuestState`, `ApplicantState`, or `ApproverState`) based on the user's role.
     - UI Testing: Manual UI testing was conducted on the login screen by simulating different input scenarios, including empty username or password fields, and incorrect username or password combinations. Each case was verified to ensure the application responded appropriately—for example, displaying error messages or preventing login—thus confirming that the UI behavior aligns with the expected user experience and validation rules.
     ![login_test.png](media/_examples/login_test.png)

2. Tests for LLM Integration
   - Code: [LLMFactoryTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/LLMFactoryTest.java?ref_type=heads) for the [LLMFactory.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/LLMFactory.java?ref_type=heads),[BaseLLM.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/BaseLLM.java?ref_type=heads),[LLMCallback.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/LLMCallback.java?ref_type=heads),[GeminiLLM.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/GeminiLLM.java?ref_type=heads)
   - *Number of test cases: 2*
   - *Code coverage: 100%*
   - *Types of tests created and descriptions:*
     - Factory Method Testing: Verifies that the factory correctly instantiates the appropriate `BaseLLM` subclass (GeminiLLM) when given a supported type and throws an exception for unsupported types. 
     - Mocking External Dependencies: Uses `Mockito` to mock the `Context` and `getString` method, ensuring the test remains isolated from Android resource files and system behavior. 
     - Exception Testing: Confirms that the factory fails fast and predictably when provided with an invalid LLM type by expecting an `IllegalArgumentException`.
     - UI Testing: Manual UI testing was conducted on the AI Assistant interface to verify Gemini model integration. The tests confirmed that user queries receive valid responses, answers are properly displayed, and clicking preset questions correctly fills the input field for submission.
    ![ai_assistant_test.png](media/_examples/ai_assistant_test.png)

3. Tests for Firebase Connection
    - *Code:* [FirebaseServiceTest.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/androidTest/java/com/example/smartpatentapplication/FirebaseServiceTest.java)
    - *Number of test cases:* 1
    - *Code coverage:* 100%
    - *Type of test:* Unit Test
    - *Test descriptions:* Try to get user's information based on user's name, and check if the fetched information is correct.

4. Test for AVL Inverted-Index Core
   - Code: [InvertedIndexAVLTree.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/InvertedIndexAVLTree.java?ref_type=heads)
   - Test class: InvertedIndexAVLTreeTest.java
   - *Number of test methods: 7*
   - *Coverage achieved: 100 % lines, 89 % branches*
   - *Types of tests created and descriptions:*
     - All four AVL rotations (LL, LR, RL, RR) by constructing minimal counter-examples. 
     - Duplicate‐keyword insertion and “keyword-not-found” paths. 
     - Alphabetic ordering returned by getAllKeywords(). 
     - Reflection is used to inspect the private root field to assert exact tree shape without exposing internals in production code.

5. Test for Tokenizer & Parser
   - Code: [QueryTokenizer.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/QueryTokenizer.java?ref_type=heads), [QueryParser.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/QueryParser.java?ref_type=heads)
   - Test class: QueryParserTest.java 
   - *Number of test methods: 11*
   - *Coverage achieved: 96 % lines, 94 % branches*
   - *Types of tests created and descriptions:*
     - Parsing of single years, year ranges, and natural-language phrases (“before 2020”, “from 2010 to 2020”). 
     - Handling of stop-words and empty queries. 
     - Sanitisation rules in QueryTokenizer (removal of punctuation, lower-casing).

6. Test for End-to-End Patent Search
   - Code: [PatentSearch.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentSearch.java?ref_type=heads) (uses [InvertedIndexAVLTree](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/InvertedIndexAVLTree.java?ref_type=heads), [SearchFilter](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/SearchFilter.java?ref_type=heads))
   - Test class: PatentSearchSuiteTest.java 
   - *Number of test methods: 7*
   - *Coverage achieved: 100 % lines, 92 % branches*
   - *Types of tests created and descriptions:*
     - Relevance ranking based on term frequency (multi-keyword queries). 
     - Levenshtein-distance spelling correction (suggestCorrections). 
     - Filter combination logic and edge cases (empty filter list, null dates).

7. Test for Firestore Integration
   - Code: [InvertedIndexFirebaseUpdater.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/InvertedIndexFirebaseUpdater.java?ref_type=heads), [InvertedIndexFirebaseLoader.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/InvertedIndexFirebaseLoader.java?ref_type=heads)
   - Test class: PatentSearchAndIndexProdTest.java 
   - *Number of test methods: 2*
   - *Coverage achieved: 68 % lines for the two Firebase helper classes*
   - *Types of tests created and descriptions:*
     - Live Firestore round-trip: write a temporary (keyword → patentID) mapping, load it back via the loader, and verify presence in the returned AVL tree. 
     - Roll-back protocol: the original document (if any) is snap-shotted in @BeforeClass and restored (or deleted) in @AfterClass, limiting the test to two writes and leaving the production collection pristine. 
     - A sanity check on PatentSearch is included to ensure the live-loaded index can be queried.

8. Tests for AVL Tree Functionality
    - *Code:* [`AVLTreeTest.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/AVLTreeTest.java?ref_type=heads) for the [`AVLTree.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/AVLTree.java?ref_type=heads), [`AVLNode.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/AVLNode.java?ref_type=heads), and [`Patent.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/Patent.java?ref_type=heads)
    - *Number of test cases:* 10
    - *Code coverage:* Line coverage: 100%, Branch coverage: 91%
    - *Type of test:* Unit Test

9. Tests for User Class
    - *Code:* [`UserTest.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/UserTest.java?ref_type=heads) for the [`User.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/User.java?ref_type=heads), [`Patent.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/Patent.java?ref_type=heads)
    - *Number of test cases:* 9
    - *Code coverage:*  Line coverage: 100%, Branch coverage: 100%
    - *Type of test:* Unit Test

10. Tests for UserDAO Logic
    - *Code:* [`UserDAOTest.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/test/java/com/example/smartpatentapplication/UserDAOTest.java?ref_type=heads) for the [`UserDAO.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserDAO.java?ref_type=heads)
    - *Number of test cases:* 6
    - *Type of test:* Android Test
    - *Test descriptions:* To get user's information based on user's name, and check if the fetched information is correct.

11. Tests Profile & Patent Log Display
    - *Code:* [`UserProfile.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserProfile.java?ref_type=heads), [`UserPatentLog.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserPatentLog.java?ref_type=heads), [`PatentLogAdapter.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentLogAdapter.java?ref_type=heads)
    - *Number of test cases: Manual testing only*
    - *Types of tests created and descriptions:*
      - **Profile Display Verification:** Confirmed that after login, the `UserProfile` screen correctly displays the current user's email and address as fetched from Firebase.
      - **Patent History Listing:** Ensured the `UserPatentLog` activity loads all historical patents submitted by the current user, showing application ID, title, and status, with correct UI formatting handled by `PatentLogAdapter`.
      - **Detailed Patent View and Withdraw Functionality:** Tapping on a submitted patent opens a detailed view where the `Withdraw` button is shown only for patents in `SUBMITTED` status. Confirmed visual accuracy and state-aware UI rendering.
      - **UI Navigation:** All navigation icons (home/user profile) were verified to route correctly between activities. Proper back-stack behavior and layout responsiveness were observed.
    <p align="center">
        <img src="media/_examples/DataShow_1.png" width="30%" />
        <img src="media/_examples/DataShow_2.png" width="30%" />
        <img src="media/_examples/DataShow_3.png" width="30%" />
   </p>

12. Tests for User Stream
    - *Code:* [`UserPatentLog.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/UserPatentLog.java?ref_type=heads), [`PatentLogAdapter.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentLogAdapter.java?ref_type=heads), [`PeriodicExecutor.java`](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PeriodicExecutor.java?ref_type=heads)
    - *Number of test cases: Manual testing with auto-triggered behavior*
    - *Types of tests created and descriptions:*
      - **Approver Role Rendering:** Confirmed that approver account (`comp6442@anu.edu.au`) is correctly recognized and greeted with a personalized profile and Pending Approvals interface.
      - **Auto-Submission Simulation:** Verified that `PeriodicExecutor` successfully injects a dummy `SUBMITTED` patent for the approver every 3 minutes, visible immediately on the approval list.
      - **Live Data Refresh:** Ensured that the `UserStream` page, upon entry, initiates a repeating task which auto-refreshes the patent log every 3 minutes without requiring manual action.
      - **Dynamic UI Update:** Demonstrated that newly injected dummy patents appeared in real time, confirming adapter refresh and UI responsiveness to backend changes.
  <p align="center">
        <img src="media/_examples/DataStream_1.png" width="30%" />
        <img src="media/_examples/DataStream_2.png" width="30%" />
        <img src="media/_examples/DataStream_3.png" width="30%" />
  </p>

13. Tests for [Transaction-Approval]
    - *Code:* N/A (Tested Manually from Front-End)
    - *Number of test cases:* 2
    - *Code coverage:* Manual testing only
    - *Type of test:* Manual test
    - *Test descriptions:*
        - Case 1: Submit a patent request on an applicant account, then go to `History Patent Log` page, wait and see if this patent's status will be automatically set from `Submitted` to `Rejected` after 15 minutes.
          ![auto-rejection-screenshot1.png](media/Screenshots/auto-rejection-screenshot1.png)
        - Case 2: Submit a patent request on an applicant account, then log out and login an approver account, go to `Pending Approval` page, wait and see if this patent's status will be automatically set from `Submitted` to `Rejected` after 15 minutes.
          ![auto-rejection-screenshot2.png](media/Screenshots/auto-rejection-screenshot2.png)
          ![auto-rejection-screenshot3.png](media/Screenshots/auto-rejection-screenshot3.png)

14. Test for Patent
    - Code: [Patent.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/Patent.java?ref_type=heads), [PatentFormMode.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentFormMode.java?ref_type=heads)
    - Test class: PatentTest.java
    - *Number of test methods: 23*
    - *Coverage achieved: 98 % lines, 96 % methods*
    - *Types of tests created and descriptions:*
        - Testing whether applicant is able to submit a patent application and then have the option to withdraw the application.
        - Testing whether the assigned approver is able to consider the application by either approving or rejecting it.

15. Test for PatentActivity
    - Code: [PatentActivity.java](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/smart_patent_project/app/src/main/java/com/example/smartpatentapplication/PatentActivity.java?ref_type=heads)
    - Test class: manual test
    - *Number of test methods: N/A, manual test*
    - *Coverage achieved: Manual testing only*
    - *Types of tests created and descriptions:*
        - Testing whether applicant is able to submit a patent application and then have the option to withdraw the application. Whether such information is reflected correctly in FB.
          - ![patent-activity-applicant-submit.png](media%2FScreenshots%2Fpatent-activity-applicant-submit.png)
          - ![patent-activity-applicant-withdraw.png](media%2FScreenshots%2Fpatent-activity-applicant-withdraw.png)
        - Testing whether the assigned approver is able to consider the application by either approving or rejecting it. Whether such information is reflected correctly in FB.
          - ![patent-activity-applicant-approve.png](media%2FScreenshots%2Fpatent-activity-applicant-approve.png)
          - ![patent-activity-applicant-reject.png](media%2FScreenshots%2Fpatent-activity-applicant-reject.png)

<br> <hr>

## Summary of Known Errors and Bugs

*[Where are the known errors and bugs? What consequences might they lead to?]*
*List all the known errors and bugs here. If we find bugs/errors that your team does not know of, it shows that your testing is not thorough.*

<!-- *Here is an example:*

1. *Bug 1:*
    - *A space bar (' ') in the sign in email will crash the application.*
    - ... -->

1. *Limitation 1:*
    - I wouldn’t call it a bug. It’s more of a limitation: our fuzzy search only matches tokens that differ by at most two characters.

2. *Limitation 2:*
    - We allow duplicated titles in patent, because in real-world dataset, this is allowed. However, in real-world dataset, they would use a `Detailed Description` column to distinguish the difference between patents that share the same name. But in our application, we removed the descriptions due to database storage limitation.

<br> <hr>


## Team Management

### Meeting Minutes
*Link to the minutes of your meetings like above. There must be at least 4 team meetings.
  (each committed within 2 days after the meeting)*
*Your meetings should also have a reasonable date spanning across Week 6 to 11.*

- [Team Meeting 1](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/Meeting%20minute/TeamMeeting1.md?ref_type=heads)
- [Team Meeting 2](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/Meeting%20minute/TeamMeeting2.md?ref_type=heads)
- [Team Meeting 3](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/Meeting%20minute/TeamMeeting3.md?ref_type=heads)
- [Team Meeting 4](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/Meeting%20minute/TeamMeeting4.md?ref_type=heads)
- [Team Meeting 5](https://gitlab.cecs.anu.edu.au/u7988619/gp-25s1/-/blob/main/items/Meeting%20minute/TeamMeeting5.md?ref_type=heads)

<hr>

### Conflict Resolution Protocol
*[Write a well defined protocol your team can use to handle conflicts. That is, if your group has problems, what is the procedure for reaching consensus or solving a problem?
(If you choose to make this an external document, link to it here)]*

*If your group has issues, how will your group reach consensus or solve the problem?*
*- e.g., if a member gets sick, what is the solution? Alternatively, what is your plan to mitigate the impact of unforeseen incidents for this 6-to-8-week project?*

This shall include an agreed procedure for situations including (but not limited to):
- A member is sick in the final week of the project.
   - Please do a proper handover, update everyone on the current progress, and have others take care of the remaining work.
- A member didn't complete the assigned task which should've been completed before the checkpoint, and the checkpoint is approaching.
   - Establish an internal checkpoint on April 19th, prior to the official one, to review everyone's progress. If anyone is unable to complete their tasks, we can reassign their work as needed.
- A member is unreachable (didn't respond messages in your agreed communication channels and emails in two days).
   - Our group doesn’t have this kind of problem because we know each other’s addresses. If we can’t reach someone by any means, we’ll call the police. If someone is intentionally ignoring messages, we’ll consider adjusting their contribution in the report.
- The team have different understandings toward the requirement of the assignment.
   - Have a meeting in advance to discuss and summarize the common ground. For the differences, we can vote as a team. All our discussions are for the team’s best interest, and based on that, we aim to maintain a good working relationship. Nothing should be taken personally.


