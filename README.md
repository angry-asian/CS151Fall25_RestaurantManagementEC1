CS 151 Restaurant Takeout App (Team NYEA)

Overview:

Slightly misleading in name, our project is a food ordering system similar to the likes of DoorDash or UberEats. When the application is running, the user will be allowed to sign in as either a customer or a manager. 

If you are a customer, the program will ask for your name and a phone number and create an account for you. Once the account has been created, you will then be able to access a menu which consists of food items and then create an order from that list of menu options. A discount is applied if you are a returning customer who has made a previous order. You are also allowed to change your phone number and delete your account.

If you are a manager, the program requires a username and PIN, preventing signing in unless one matches within the database. Once the login is successful, managers will have the opportunity to create a new account, delete their existing account, change the prices of food and restock items. 

—------------------------------------------—------------------------------------------

Design:

Our program’s core classes consist of a Manager, Customer, OrderCheckout, Database, and Inventory class, with Order and FoodItem classes that focus on storing data. 

Manager and Customer are subclasses of the User class, sharing the capability of deleting themselves and the ability to process orders, creating or completing, respectively. 

Inventory and Database implement a Storage interface, where Inventory stores all the “physical” information of the food stock, while Database stores the “digital” information, including Manager, Customer, Order, completed orders, and the amount of money gained.

The customer then communicates with OrderCheckout, where OrderCheckout houses temporary information before an official order is placed, and prevents the accidental creation of an unfinished order. OrderCheckout also finalizes the final price found in Database.

Manager has the capability of changing prices, increasing the stock in Inventory, and processing created orders, choosing whether to confirm or deny the Orders in the Database from going through. 

—------------------------------------------—------------------------------------------

Installation Instructions:

#1) Clone:  git clone : 

https://github.com/Ab2d248/CS151Fall25_RestaurantManagement.git

#2) cd <your-repo>

#3 Compile the .java files into bytecode
E.g:
javac app/*.java 
java app.Main

#4 Follow the instructions on terminal


—------------------------------------------—------------------------------------------

Usage:

Initially, the user is prompted whether to begin the application’s UI or EXIT, where EXIT will end the program at any step. Then use the program in the input on the keypad, choosing between option prompts in the terminal, For example. Users can enter ‘’1’ to go to a directory.

Then, the user can choose whether they are a customer or a manager. If the user selects as Customer, the UI provides the opportunity to either create a new account or log into an existing account. Once the login section is complete, the user is able to enter the customer page, able to add items to cart, process the final order, and delete the account.

If the user selects a manager, they will be prompted to input a Manager username and PIN, preventing them from logging in if those parameters are not met. Once the login section is complete, the user will enter the Manager page, allowing the user to look at information in the inventory and database, while being able to process orders, either deleting or confirming the order. The manager can also delete Customers, add new Managers, and delete the current Manager.


—------------------------------------------—------------------------------------------

Team Contributions:

—Abhik—
- Worked on OrderCheckout, and connected with Manager, Customer, Database, and UI
- Implemented customer interaction with Order creation
- Added FoodItem implementation across classes instead of storing items as Strings
- Performed UI debugging in late-stage development

—Ethan—
- Project Leader 
- Planned out unified project
- Managed tasks and explanations between team members
- Ensured communication between classes
- Dealt with bugfixing and class communication
- Final UI changes and unit tests

—Nam—
- Worked on the UI
- Implement Login, Session management.
- Account Creation and Deletion

—Yug—
- Worked on Database, Inventory, Manager, and User (changes were made by other members)
- Implemented some of the Manager Methods and worked on connecting Manager and Database.
- Worked on the initial stages of UI class.
- Implemented the first set of Unit Tests to valide code functionality.
- Created the UML Diagram (refined by other members)
- Took initiative to coordinate meeting times to discuss the project and ideate its execution.

