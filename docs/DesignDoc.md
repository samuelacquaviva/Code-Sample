---
geometry: margin=1in
---
# U-Fund Project Design Documentation


## Team Information
* Team name: Team 2
* Team members
  * James Ji
  * Andrea Egan
  * Sam Acquaviva
  * Nathaniel Jarrett

## Executive Summary

The U-Fund application is a customizable donation platform designed specifically for a non-profit organization with diverse and evolving needs. Unlike one-size-fits-all platforms, U-Fund allows organizations to create a personalized digital storefront that displays specific needs such as monetary donations, food and water, medical needs, or educational needs. Each need is listed transparently, allowing patrons to engage in more meaningful, targeted donations.

### Purpose
This project involves designing and building a full-stack web application for a small non-profit organization to manage and fulfill various types of needs. The app will support both organization managers to maintain needs and external helpers (users) to contribute to these needs. Helpers will be able to create an account and contribute through browsing, searching, and selecting needs posted by the organization manager.

### Glossary and Acronyms

| Term           | Definition                                                         |
|----------------|--------------------------------------------------------------------|
| admin          | The Manager's username                                             |
| Checkout       | Where a helper can contribute to the needs in their funding basket |
| Funding basket | Where a helper can store needs they want to contribute to          |
| Helpers        | Users who contribute to needs                                      |
| Manager        | User who creates/edits/modifies needs                              |
| MVP            | Minimum Viable Product                                             |
| MVVM           | Model–View–ViewModel architecture pattern                          |
| Need           | A need being contributed to in the U-Fund software                 |
| SPA            | Single Page Application                                            |

<div style="page-break-after: always;"></div>

## Requirements

The goal of the website is to allow people to fund the needs of the organization. Needs are created and managed by the managers and these changes can be seen by anyone on the website. After logging in, helpers are able to search for and add needs to their funding basket. Afterwards, they can checkout to fund the need.

### Definition of MVP

The user will be able to browse available needs after logging in as a helper and add the needs to their funding basket. At checkout, the user may remove any needs they no longer wish to support and fund the needs they do wish to support. The user's account will be saved, so if they leave and come back, their basket will retain all information from their last session.
U-Fund Managers login via the username "admin"; after logging in, they may create new needs, edit existing ones, or delete a need completely from their cupboard.

### MVP Features

* Epic: Account & Login Functionality

As a User I want to create an account so that I can login into the U-fund application as either a Helper or Manager.

* Epic: U-Fund Manager Functionality

As a U-Fund Manager I want to be able to manage needs so that users will be able to access and fund the needs.

* Epic: Helper Functionality

As a Helper I want to be able to browse, select, edit, and checkout needs.

* Epic: Data Persistence

As a user, I want to changes made within the application to persist across sessions.

### Enhancements

No 10% feature was implemented as we were a team of only four people.

<div style="page-break-after: always;"></div>

## Application Domain

This section describes the application domain.

![Domain Model](Domain_Model.png)

The domain model contains 7 different entities as of Sprint 4. The model starts with the user, 
which is either a helper or a manager, and covers the various functionalities that they have 
access to. One of the most important domain entities is the need, which both the manager and
helper regularly interact with. The manager creates and adds any amount of needs to their 
cupboard, and the helper browses and adds said needs to their funding basket.

<div style="page-break-after: always;"></div>

## Architecture and Design

This section describes the application architecture.

### Summary

The following Tiers/Layers model shows a high-level view of the webapp's architecture. 

![The Tiers & Layers of the Architecture](architecture-tiers-and-layers.png)

The web application, is built using the Model–View–ViewModel (MVVM) architecture pattern. 

The Model stores the application data objects including any functionality to provide persistence. 

The View is the client-side SPA built with Angular utilizing HTML, CSS and TypeScript. The ViewModel provides RESTful APIs to the client (View) as well as any logic required to manipulate the data objects from the Model.

Both the ViewModel and Model are built using Java and Spring Framework.

<div style="page-break-after: always;"></div>

### Overview of User Interface

This section describes the web interface flow; this is how the user views and interacts with the web application.

#### General User flow:

![Login Interface](user-flow-screenshots/home.png)
A user first arrives on the home page allowing them to either login as a helper or manager, create an account, or browse as a guest. Each page afterward will feature a navigation bar that'll allow users to navigate the site and login/logout.

<div style="page-break-after: always;"></div>

#### Guest Flow:

![Guest Browse Page](user-flow-screenshots/guest-browse-page.png)
After choosing to browse as a guest, the guest is routed to the browse page. From there the guest can browse the selection of needs that are currently available, but they will not have a funding basket to add needs to and the overall feature is disabled for them.

<div style="page-break-after: always;"></div>

#### Helper flow:

![Browse Page](user-flow-screenshots/helper-browse-page.png)
After logging in as a helper, the helper is routed to the browsing page. There, the helper can browse the cupboard of needs currently available and refine the list being displayed through a selection of filters. Helpers can choose to add a need to their funding basket through the add button on each need card after inputting the amount they wish to contribute. They can then view those needs in their funding basket through the cart button located on the navigation bar. 

![Checkout Page Mockup](user-flow-screenshots/checkout-page.png)
On the checkout page users are able to either delete needs from their funding basket or checkout and contribute to the needs they have in their funding basket. 

<div style="page-break-after: always;"></div>

#### Manager flow:

![Manager Page](user-flow-screenshots/admin-browse-page.png)
After logging in as a manager, the manager is routed to the browsing page, but instead of having the standard navigation bar like helpers do, an admin control bar is displayed containing an add button to create new needs for helpers and a logout button. On top of that, need cards have their add to cart button replaced with an edit button and delete button.

![Create a Need Interface](user-flow-screenshots/create-modal.png)
When the add button is selected, a create need modal is opened allowing managers to add a new need to the cupboard or cancel and exit out of the modal. Once the inputs are validated and created, the modal will close and the new need will be displayed in the list.

![Edit a Need interface](user-flow-screenshots/edit-modal.png)
When the edit button is selected for a specific need, an edit need modal will appear and have its form pre-filled with the current data. Once the inputs have been validated and the update button is pressed, the modal will be closed and the respective need will be updated and displayed.

![Delete a Need interface](user-flow-screenshots/delete-modal.png)
When the delete button is pressed, a confirmation modal will appear for the manager to confirm the deletion.

<div style="page-break-after: always;"></div>

### View Tier

#### Summary

Upon entering our web application, users are brought to the login page where they have three options: browse as a guest, log in with an account, or create an account.

- If browsing as a guest, then the user is brought to the browsing page where they can search needs and sort needs. Guests are not allowed to interact with the need cards, but can see how much each need has raised and what each need's goal is. On the navigation bar at the top of the page they can click on the home icon or the login icon to be brought back to the login page.

- If a helper in a username in the username field, they can log in by clicking the login button. If the username is not already in the system, then the user will be prompted to click the create account button to create an account and be logged in. The user is then logged in as a helper and brought to the browsing page. Helpers have the same functionality as when browsing as a guest, but with more features. On each need card they now have the option to enter an amount they want to contribute and add the need to their funding basket. Once the need is in their basket, the need card will update to reflect this and give the option to remove the need from their basket. After the helper has selected all the needs they want to contribute to, they can click on the shopping cart icon on the navigation bar to be brought to the checkout page. Here, a helper can see all the needs in their funding basket and remove needs if they want to. Once satisfied with their selection, helpers can click on the checkout button at the bottom of the page to fund their needs and remove them from their basket. At any time, helpers can log out by clicking the log out button on the navigation bar.

- If a manager types in the "admin" username in the username field and logs in, then they are brought to the admin page. In the admin page, managers can see the entire cupboard, search and sort needs, and create new needs by clicking the plus icon on the admin bar. Doing so will prompt the manager for a need name, type, initial accumulated amount, and initial goal. After a need is created, the cupboard will be automatically updated to show the new need. Apart from creating new needs in the admin bar, managers can also edit the type, accumulated amount, and goal amounts of each need in the cupboard by clicking the pencil icon on a need card. Additionally, a manager can click on the trash can icon on a need to delete it from the cupboard and remove it from the helper's view. At any time, the manager can log out by clicking the log out button in the admin bar.

<div style="page-break-after: always;"></div>

#### Sequence diagrams

Helper add need to funding basket feature:
![Helper add need to cart feature sequence diagram](Helper-add-need-to-basket-sequence-diagram.png)

Manager create need feature:
![Manager create need feature sequence diagram](Manager-create-need-feature-sequence-diagram.png)

<div style="page-break-after: always;"></div>

### ViewModel Tier

#### Summary

**<u>Angular:</u>**

Cupboard Service - Handles communication between the front and back end for cupboard operations and manipulations. Sends HTTP requests to the CupboardController. Updates UI according to the HTTP responses from the CupboardController.

User Service - Handles communication between the front and back end for user operations. Sends HTTP requests to the UserController. Updates UI according to the HTTP responses from the UserController.

**<u>Spring:</u>**

CupboardController - Receives HTTP requests for cupboard operations. Communicates with the Model Tier to manipulate needs in the cupboard as specified by the request. Returns an HTTP response to the Cupboard Service.

UserController - Recieves HTTP requests for user operations. Communicates with the Model Tier to get and manipulate users in the system. Returns an HTTP response to the User Service.

#### UML Class Diagrams

Cupboard Classes:
![Cupboard ViewModel tier UML class diagram](Cupboard-ViewModel-Tier-UML-Class-Diagram.png)

User Classes:
![User ViewModel tier UML class diagram](User-ViewModel-Tier-UML-Class-Diagram.png)

<div style="page-break-after: always;"></div>

### Model Tier

The Model Tier contains 4 primary classes:

- The Need class which represents a need, each of which has a name, type, monetary goal, and donation total.

- The Cupboard class represents a manager's needs cupboard. The cupboard object is used to store the manager's
needs and has the necessary search, add, and remove methods.

- The User class represents a user, and contains the necessary fields for a username and a funding basket.
Additionally the user class has methods for comparing users for equality.

- The NeedType enum represents a needs type, which can be either monetary or a good. This is done so that end users
can decide whether to donate money directly to a cause or to buy goods for a cause.

The Model Tier also covers the persistence interfaces and classes in the domain which need to interact in some way with I/O, given
the tier's direct connection to storage:

- The CupboardDAO interface defines the necessary methods that a data access object would need to implement to be used for Cupboard persistence functionality.

- The UserDAO interface defines the necessary methods that a data access object would need to implement to be used for User persistence functionality.

- The CupboardFileDAO class implements CupboardDAO and utilizes the file system for the cupboard persistence functionality.

- The UserFileDAO class implements UserDAO and utilizes the file system for the user persistence functionality.

<div style="page-break-after: always;"></div>

#### Cupboard Model & Persistence

The Cupboard class has a dependency on the need class to represent individual need in the cupboard. The need class depends on the NeedType enum since one of the need fields is the type.

![Cupboard Model](Cupboard_Model.png)

The Need class has four fields which store its name, type, the need's goal (how much the need wants to raise), and the amount accumulated so far. Other than the constructors, the only other important methods are getters, setters, and hashCode. The hashCode is used elsewhere for creating a HashMap with the needs. The hashCode hashes based on the name since two separate needs cannot have the same name.

The NeedType enum is used by the need class for what types of needs are possible.

The Cupboard class is the main part of the model tier that the DAO communicates with to manipulate the manager Cupboard. The Cupboard has one field which is a Map<String, Need>. A map is used to store the needs to make finding needs faster since most http requests for the cupboard involve identifying a specific need by its name. The rest of the methods in the cupboard involve manipulating the needs in the map such as removing, updating, getting, or creating specific needs.

The CupboardDAO stores the needs in the file system as a list. When loading the Cupboard, a new Cupboard object is created and is given the list of needs that was stored.

<div style="page-break-after: always;"></div>

#### User Model & Persistence

The User class is a standalone class in the model tier representing the user. It does not depend on or have any interaction with the Need or Cupboard classes since the User only stores the names of the needs in their Cupboard.

![User Model](User_Model.png)

The User class has two fields: a username and a funding basket. The funding basket is a Map<String, Double> where the String is the need's name and the Double is the amount that the user entered to contribute. The Double will always be positive (since you can't contribute negative money to needs), which will be filtered on the front end. The User class assumes that if a new need is added to the basket that it is both a valid need and a valid amount to contribute to the need. 

The methods in the User class serve to manipulate and retrieve the funding basket. Since the User class does not interact with the Cupboard model, the funding basket is not immediately updated when Needs are deleted by the manager. The funding basket should be checked whenever the User enters the checkout page and Needs can be removed based on which ones are no longer present in the Cupboard. Waiting until checkout to prune the dead needs makes it so if a manager accidentally deletes a need and re-creates it, the User will not be affected by the change as long as the name remains the same.

The complete list of Users is kept in the UserFileDAO where specific Users can be searched for. The Users are stored in the file system as a the list.

<div style="page-break-after: always;"></div>

## OO Design Principles

### Low Coupling
Low coupling states that developers should attempt to minimize dependencies between classes. 

To follow the Low Coupling principle, the Spring injection feature is used to ensure classes have minimal dependencies.
For example, the CupboardController class does not directly depend on specific data accessing logic such as the CupboardFileDAO class. 
Instead, it relies on the CupboardDAO interface which gets injected into the controller by the Spring Framework. This principle is also applied in the Angular application to ensure our components are easily reusable. For example, our custom Modal component has no dependencies and is easily modifiable, allowing it to be implemented wherever need be. For our case, we used it for our Create Need Button, Delete Button, and Edit button.

### Single Responsibility
Single responsibility states that each class should only be responsible for one purpose.

In order to adhere to the Single Responsibility principle we created a separate cupboard object to store needs. 
This allowed the management of needs to happen in one place, giving it a single responsibility, maintaining the 
collection of needs. This implementation pattern is also extended to all other classes in the backend. Similarly, the UI modules are divided into small components where each have their own intended functionality. 
Each component handles a separate part of the UI such as the login page, navigation bar, and need card. This 
allows for potential reusability and higher maintainability.

### Law of Demeter
The Law of Demeter states that each class should only talk to its neighbors and avoid manipulating objects it is not directly connected to.

In order to implement and follow this principle we created a cupboard object which stores and manipulates needs for the CupboardFileDAO. 
The cupboard object handles all the interaction between the CupboardFileDao and the Need class. Since CupboardFileDAO does not directly have access to the needs, the 
CupboardController talks to the CupboardFileDAO to manipulate the cupboard so there are no dependencies between the CupboardController and the Cupboard. 
A similar structure is used for the UserController, UserFileDAO, and User classes where the UserController talks to the UserFileDAO to manipulate Users. Communication between the API and the UI is done through service files in angular that are specific to each controller/route, so the UI has no dependencies on the model or the DAOs.

### Open/Close
The Open/Close principle declares that software entities should be open for extension, but closed to modification.

In order to abide by the Open/Close principle, our Spring API relies on interfaces and Spring native injection to ensure extensibility
while also closing them to modification naturally. While on the Angular side, some components are created to allow nested components using `ng-content` to allow extensibility/reusability.
However, these components can be modified directly outside of the file, but it is strongly discouraged unless needed for reactive styling.

<div style="page-break-after: always;"></div>

## Static Code Analysis/Future Design Improvements
After using the SonarQube analysis tool, we discovered many maintainability and readability issues in our backend and frontend code. All of which are very easy and quick to fix. If the team had additional time we could easily solve them.

Examples of some prevalent issues:

#### Backend Maintainability Issue 1
![Sonar Issue 1](./sonar-screenshots/sonar-issue-1.png)

SonarQube states that this issue results in a performance penalty due to the string concatenation used in `LOG.info('POST /needs ' + need)`. This is caused by the string concatenation being performed every time the method is called. For our scenario, SonarQube specifically recommends using the built-in string formatter, giving us this solution: `LOG.info(String.format("GET /needs/%s", name))`

<div style="page-break-after: always;"></div>

#### Backend Maintainability Issue 2
![Sonar Issue 2](./sonar-screenshots/sonar-issue-2.png)

SonarQube marked this as an issue due to JUnit5 test classes and methods being more tolerant regarding their visibility. Thus, SonarQube recommends setting them to have default package visibility to improve readability.

#### Frontend Maintainability Issue 3
![Sonar Issue 3](./sonar-screenshots/sonar-issue-3.png)

This issue was raised by SonarQube because the `||` operator does not provide a default value when dealing with null or undefined like how `??` does. It claims that the `??` operator is safer and shorter than relying upon chaining logical `||` expressions.

<div style="page-break-after: always;"></div>

## Testing

As of the sprint 2 release, 10 user stories have been tested.
All acceptance criteria have been met for the stories implemented.
Below is the Acceptance Test plan as of the start of sprint 3:
![Acceptance Test Plan Sprint 3](acceptance-test-sprint3.png)

As of the sprint 3 release, 17 user stories have been tested.
All acceptance criteria have been met for the stories implemented.
Below is the Accceptance Test plan as of the start of sprint 4:
![Acceptance Test Plan Sprint 4](acceptance-test-sprint4.png)

<div style="page-break-after: always;"></div>

### Acceptance Testing

As of sprint 4, we have 36/36 acceptance tests that pass.
All stories have been implemented or completed.

### Unit Testing and Code Coverage

Below is our testing coverage as of the start of Sprint 3:
![Testing Coverage](Coverage1.png)

As a team, we planned to test each method and ensure that each line was utilized in the tests.
As of Sprint 3, our overall coverage is 98%.

Below is our testing coverage as of the end of Sprint 3:
![Testing Coverage](Coverage2.png)

As of Sprint 4, our overall coverage is 98%.

## Ongoing Rationale

(2025/06/25): Sprint 2 - The team collectively decided to remove the ID field from our cupboards map in order to reduce confusion when editing needs in the backend. Despite causing the removal of the "edit need name" feature, this greatly improved our workflow as our backend code up to this point was struggling with consistency between authors.

(2025/07/08): Sprint 3 - The team collectively decided to switch the funding basket field within our user class from a collection to a map. This allowed us to keep track of how much a helper can fund a need when said need is added to the user basket. This improved our backend code at no cost and with relatively little impact to existing backend code.

(2025/07/15): Sprint 3 - All acceptance criteria pass. All user stories have been implemented and tested. There are no more features left to add for the scope of this project.

(2025/07/23): Sprint 4 - The MVP has been fully implemented, tested, and there are no more major bug fixes. The code is complete.