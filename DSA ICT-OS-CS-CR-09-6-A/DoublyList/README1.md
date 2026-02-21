Project: Browser Navigation Simulation
Overview
This project simulates a simple web browser navigation system using a doubly linked list. Each page visited is represented as a PageNode, and the Browser class allows navigation backward and forward through the browsing history.

Features
Visit a page: Adds a new page to the browsing history.

Back navigation: Moves to the previously visited page if available.

Forward navigation: Moves to the next page if available.

Structure
Browser.java  
Contains the Browser class with methods:

visit(String url) → Visit a new page.

back() → Go back to the previous page.

forward() → Go forward to the next page.

PageNode.java  
Represents a single page in the browsing history with:

url → The page’s address.

prev → Link to the previous page.

next → Link to the next page.