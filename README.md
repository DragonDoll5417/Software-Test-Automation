# Software-Test-Automation
I am too lazy to separate my code stuff

# How can I ensure that my code, program, or software is functional and secure?
I made sure that my software is functional and secure by adopting a skeptical tester's mindset and validating all of the inputs before they can corrupt the application state. If you look in Contact.java, you'll see that every field is protected by strict validation checks in both constructor and setter methods and throwing an IllegalArgumentException when there is null values or invalid string lengths are passed. The way I verify that these safeguards work was by combining black box testing and white box testing. I also used JUnit assertions like assertThrows for ContactTest.java and verifying duplicate ID rejection in ContactServiceTest.java to make sure that the application can handle unexpected inputs smoothly.

# How do I interpret user needs and incorporate them into a program?
The way I interpreted the users needs is by translating high level business rules into concrete enforceable code constraints and corresponding unit tests. For an example, the customer requirements dictated that a contact ID must be unique and no longer than 10 characters, first and last names can't exceed 10 characters, and addresses can't exceed 30 characters. The way I incorporated these rules is by incorporating them straight into the Contact domain model and built ContactService around the unique ID lookups to prevent duplicate entries. 

# How do I approach designing software?
The way I approached software design is by separating the domain models from the service operations and structuring code for maintainability and efficient testing. Isolating the data validation inside of Contact.java and encapsulating list management, like addContact or deleteContact, inside of ContactService.java, each class has a clear, single responsibility. I carried this approach into my test suites as well by using JUnit's @BeforeEach annotation in ContactServiceTest.java to set clean test objects without duplicating set logic, which helps keep the codebase scalable and reduces any long term technical debt.

# Happy Holidays
