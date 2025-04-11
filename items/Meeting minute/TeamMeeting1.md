# [DHMTZ Lab]

## Team Meeting [01] - Week [mid-term break] - [6 April 2025] (18:00 - 19:00)
**Absent:**
n/a
**Lead/scribe:** 
Hannah HU

## Agreed Procedure
Stand up Procedure: 
- Since this is our first team meeting, Hannah led the discussion and went through the assignment requirements with contribution from other team members
- We have exchanged ideas re: what application we would like to build in the next couple of weeks

## Agenda Items
| Number   |                                                                  Item   |
|:---------|--------------------------------:|
| [01]     |[Overall review of the project]                                          |
| [02]     |[Braining storming & discussion: what are we going to build together?]   |
| [03]     |[Set up a schedule of development activities]                            |
| [04]     |[Brain storming and discussion re: a (thought-through) planned structure of our code (code skeleton in our project or UML)] |
| [05]     |[Determine the roles of each member, and tasks distribution]             |
| [06]     |[Wrap up what has been discussed and schedule next meeting date and time]|

## Meeting Minutes
- [Summary of the progress reports, discussions, decisions, and matters to be confirmed from the meeting.]

### Report - Summary of progresses
- Our first team meeting was held successfully
- We have discussed and successfully reached agreement re: what application we are going to develop
- We have set up future meetings to further allocate tasks etc

### Detailed Discussions Notes
Hannah: Thanks very much everyone for joining the meeting. I will quickly go through the project requirements, then we can start discussing what content we would like to build. 
Hannah going through the requirements specified for the project, referring to webpage “gpSpec”.

Hannah: Now we know what we are expected to do in this project. Do we have any ideas? If not, I can give it a go. I’ve been thinking about an IP, specifically patent Android App, which could help Gov improve efficiency by receiving patent applications through the App and allowing people to search and manage their patents using the App. What do you reckon? Tilun and I have created a sample UI using Figma, let me share the screen with you. In the App, we might need to have “Search”, “Register patent” and “Manage patent” such kind of functions. Of course our users can log in/sign up. (Figma screenshot please see Attachment B)

Wenyu: That’s a good idea. Can I ask if we could have any p2p functions in this App?

Hannah: Yes, the applicants could be either non-lawyers or lawyers representing them. They can search and find the lawyers listed in the App and communicate with them re: registering and managing their Apps on their behaves – so basically, IP Australia could offer this platform for both non-lawyers and lawyers to sign up and then they can work together to get the patent registered etc.


Wenyu: Then I think it is great, we can do it.

Hannah: How about others?
Jingwen, Tilun and Zikang all agreed with this proposal.

Hannah: Okay then, we can then work towards checkpoint 1 which will be in week 8 on Thursday, that is 24 April 2025, so we’ve only got 2.5 weeks. We will need to 
Set up a schedule of development activities
Have a (thought-through) planned structure of our code (code skeleton in our project or UML)
Determine the roles of each member, and tasks distribution
Wenyu, you worked as a project manager before, so we’d be grateful for your views. How do we get started?

Wenyu: We can discuss the features and generate UML, then allocate tasks based on classes/features.

Jingwen: Sounds good. We need five extra features.

Wenyu: If we do p2p, then we’ve already got… would that be three extra features?

Tilun: Yes, because each of them has a separate difficulty rating.

Wenyu: That makes sense.

Hannah: We can have search features like using filters, there would be five then.

Jingwen: We can also have a think about UI, that is to allow rotation of the screen.

Wenyu: That might be quite complicated to adjust the screen buttons etc display. But we can have a think about it.

Tilun: We can use Google location services, for example, clients from a specific State can find lawyers in that State.

Wenyu: Nice!

Zikang: How about having a forum allowing people to discuss and exchange ideas?

Wenyu: That might be too complicated to implement besides our other features given the limited time we’ve got.

Hannah: Cool, with those five extra and more features in mind, we can then start creating our UML today and have another chat tomorrow? Do we wanna shared access to Lucid?

Wenyu: I reckon we could just do it by ourselves and then come up with some ideas and discuss, before all working together on Lucid.

Hannah: Sounds good.

Jingwen: We need three design patterns as well, log in and log off could be state design pattern.

Zikang: And also we can have factory design pattern.

Wenyu: What is that for?

Zikang: That could be used for different users.

Hannah: That’s good, like we have lawyers and non-lawyers.

Wenyu: Sounds great! Please also have a think about the third design pattern by tomorrow’s meeting.

Hannah: Sure. Is there anything else people would like to discuss?

Jingwen: Did Wenyu want us to create our own branches?

Wenyu: Yes, I am managing the repository. Please create your own branch and commit frequently. This could be done once we have all main App pages related classes created tomorrow based on our UML, then we can go from there.

Hannah: Maybe you can demonstrate tomorrow so that everyone is clear about your request?

Wenyu: Sure. Also the conflict resolution, shall we discuss? What if a member is sick in the final week of the project?

Hannah: We will need to ask for a proper handover to update everyone on the current progress, so that we can have others take care of the remaining work. We do not want to be too harsh, if that person has been contributing to the project, then not finishing something allocated to him/her because he/she is sick is understandable.

Wenyu: Agreed. What is a member didn't complete the assigned task which should've been completed before the checkpoint, and the checkpoint is approaching? I think we can establish an internal checkpoint on April 19th, prior to the official one, to review everyone's progress. If anyone is unable to complete their tasks, we can reassign their work as needed.

Zikang: Sounds great.

Wenyu: What if a member is unreachable (didn't respond messages in your agreed communication channels and emails in two days)? Well our group doesn’t have this kind of problem because we know each other’s addresses. If we can’t reach someone by any means, we’ll call the police. If someone is intentionally ignoring messages, we’ll consider adjusting their contribution in the report.

Wenyu: What if the team have different understandings toward the requirement of the assignment?

Jingwen: We can have a meeting in advance to discuss and summarize the common ground. For the differences, we can vote as a team. 

Hannah: All our discussions are for the team’s best interest, and based on that, we aim to maintain a good working relationship. 

Wenyu: Nothing should be taken personally. By the way, I just found this patent data base, I will share the link.

Tilun: This Googles patent list is good, but what does this column mean? If we are not sure, maybe we do not need to use all of its information.

Wenyu: Sounds good.

Jingwen: I have a question about state design pattern. Do we want the users to use different functions before and after they log in?

Tilun: Yes, like you cannot register a patent until you log in.

Jingwen: Okay.

Hannah: Okay, that’s an hour! If we don’t have anything else to discuss, I will call off the meeting, thanks everyone for attending the meeting!

Meeting ended.

### Attachments - draft UI
![img.png](../media/Screenshots/Meeting1-UI1.png)
![img_1.png](../media/Screenshots/Meeting1-UI2.png)

### Summary of decisions
- Patent registration application is what we are going to develop in the next couple of weeks
- We will have regular meetings checking members' progress
- We will work together as a team and make sure what we do is for the team's best interest

### Matters to be confirmed
- UML to be discussed next day on 7 April 2025
- Roles will be discussed and decided once UML is ready

## Action Items
| Task  | Assigned To |    Due Date    |
|:------|:-----------:|:--------------:|
| [UML] | [everyone]  | [7 April 2025] |

## Scribe Rotation
The following dictates who will scribe in this and the next meeting.
| Name |
| Hannah HU on 6 April 2025| 
| Jingwen Zhang on 7 April 2025|
| Wenyu Dai date TBC|
| Zikang Tang date TBC|
| Tilun Meng date TBC|