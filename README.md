# CSC-154-Campus-Coffee-Shop-Ordering-System

# Description:
	The campus coffee shop is tired of writing orders on paper cups. They want a simple digital system where students 	can place an order, baristas can see the queue and mark drinks as "done," and the manager can update the menu. The 	Campus Coffee Shop Ordering System is a java-based program that was designed to make drinks at a campus coffee 		shop easier and more organized. 

	*Note: This project was developed as part of a software development course.*

Features:

	Student:
		* View the drink menu
		* Select a drink to order
		* Customize size (small, medium, or large)
		* Choose milk option (regular, oat, or almond)
		* View the total
		* Receive an order number
		* Check the status of an order

	Barista:
		* View the order queue
		* See order details
		* Update order status (Pending, In Progress, Done)

	Manager:
		* Access manager menu through main menu
		* View available drinks
		* Add new drinks
		* Update existing drink names and prices
		* Remove drinks no longer available

## Required Technology:
	* Visual Studio Code or another Java-comparable environment
	* Java Development Kit - JDK 17 or newer
	* A terminal or command prompt
	*For version control, access to Git and GitHub*

## How to get the project
	* There are two ways to get the program
		1. Clone the Repository
			- Open a terminal and enter:
				*git clone https://github.com/ebay819/CSC-154-Semester-Project-Campus-Coffee-Shop-Ordering-System.git
		2. Download the repository as a ZIP file from GitHub and extract it. 
	
### How to run the program using Visual Studio Code:
	* Ensure latest Java JDK is installed. 
	* All files must be located in the same folder.
	* Open new Terminal and run the following commands:
			*javac MenuItem.java Order.java CampusCoffeeShop.java*
      		*java CampusCoffeeShop*

### Project Structure
	CampusCoffeeShop/
	|
	|-- CampusCoffeeShop.java (*contains main application, student ordering system, barista menu, manager menu, and logic*)
	|-- Order.java (*contains the order class used to store order information*)
	|-- MenuItem.java (*contains the MenuItem class used to store drink information*)
	|-- README.md 

## Limitations
	This project is currently a console-based Java application. Orders and menu changes are only stored in the program memory while the program is running. Information is not permanently saved to a database. When the program is closed, all newly created data is lost. This program is designed to be a working prototype showing the basic ordering and management process of a campus coffee shop. 

### Creator Information 
	Project: Campus Coffee Shop Ordering System
	Program Language: Java
	Course: Software Development
	




