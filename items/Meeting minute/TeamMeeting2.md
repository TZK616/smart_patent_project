# DHMTZ Lab


## Team Meeting 2  - April 7 (19:00-20:40)
**Absent:** Everyone is present
<br>
**Scribe:** Jingwen Zhang

## Agreed Procedure
Stand up Procedure:
- Each team member briefly shared their progress, upcoming tasks, and any blockers. No major issues reported.


## Agenda Items
| Number   |                            Item |
|:---------|--------------------------------:|
| [01]     |    Share each one's UML diagram |
| [02]     | Determine final custom features |
| [03]     | Determine application prototype |

## Meeting Minutes
- Everyone shared and explained their own UML ideas, and the initial version of the final UML was decided.
- Team members proposed potential custom features. After discussion, six additional features were selected for implementation.
- A UI prototype was developed and reviewed. Suggestions for improving usability were discussed.

### Report - Summary of progresses
- Custom features determined.
- Application prototype defined.

### Discussions
- Design approaches and modules included in the UML diagram.
- Custom features included in the application.
- UI design of the application.

### Summary of decisions
- The application will focus on patent application and approval processes.
- There will be two types of users: Clients and Approvers.
- The application includes:
    - Find patents
    - Register patents
    - Withdraw the patent application
    - Evaluate the patent application
    - Profile for clients and approvers
    - Notification
- The application included six custom features.
    - [Search-Invalid] (Medium)
    - [Search-Filter] (easy)
    - [Data-GPS] (easy)
    - [Data-Profile] (easy)
    - [Transaction-Approval] (hard): If the approver does not approve within 60 days, the request will be automatically rejected.
    - [Interact-Noti] (medium)：A notification will be sent to the approver when they have more than 5 pending cases awaiting approval. Urgent notifications will be triggered under the following conditions:(1)The approver has at least one case that has not been approved for over 30 days;(2)A case submitted by a client has been approved.
- The UI is shown as below.
![Meeting2-UI1.png](../media/Screenshots/Meeting2-UI1.png)
![Meeting2-UI2.png](../media/Screenshots/Meeting2-UI2.png)

### Matters to be confirmed
- The final UML diagram.
- Tasks allocation.

## Scribe Rotation
The following dictates who will scribe in this and the next meeting.

|     Name      |
|:-------------:|
|   Hannah Hu   |
| Jingwen Zhang |
|   Wenyu Dai   |
|  Zikang Tang  | 
|  Tilun Meng   |