# WGU D288 Performance Assessment: Travel Website Rewrite Project
By Ernest Niiquaye
Started on: July 8th, 2025, Monday
Finished on: TBD.

## First Commit - Task A and B - July 8th, 2025, 10:00 pm:
1. The project was started with Spring Initializer,
   Creating a Spring Boot Java project with the
   following dependencies:
   1. Spring Data JPA (spring-boot starter-data-jpa)
   2. Rest Repositories (spring-boot starter-data-rest)
   3. MySQL Driver (mysql-connector-jpa)
   4. Lombok
2. The new project was connected to the Java 
   Developer's WGU GitLab Environment, by cloning the
   project from GitLab, and copying the java files
   to the newly cloned project.
3. The added files in the local system were sent to the GitLab environment
   along with the commit message.

## Second Commit - Task C - July 9th, 2025, 11:30 am:
1. Five new packages were added to the "src/main/java/
   ernest.travel_website_rewrite" package: "controllers",
   "dao", "entities", "services", and "config".
2. The "application.properties" file had information added
   to it from "C:\LabFiles\application.properties" in the lab material.
3. The "config" package had the file "RestDataConfig.java"
   copied into it from "C:\LabFiles". It will be modified
   later as the project develops.

## Third Commit - Task D - July 10th, 2025, 8:30 pm:
1. Nine new entities were created in the "entities" package:
   "Customer", "Division", "Country", "Cart", "CartItem",
   "Vacation", "StatusType", "Excursion", and "ExcursionCartItem".
   They were populated with the appropriate variable types, 
   and the appropriate annotations, and methods for the entities 
   were created. However, it is not certain how the
   "ExcursionCartItem.java" file will be used by the program,
   if it will be used at all.

## Fourth Commit - Task E - July 11th, 2025, 12:45am:
1. Seven new interfaces were added to the "dao" package:
   "CartItemRepository", "CartRepository", "CountryRepository",
   "CustomerRepository", "DivisionRepository", "ExcursionRepository",
   and "VacationRepository".
2. Afterwards, the code was run to test the API. After doing a few
   updates to the "Cart", "CartItem", "Customer", "Division", and
   "Excursion" entities, the api ran very well.

## Fifth Commit - Task E - July 11th, 2025, 10:50am:
1. Cross-Origin support was added to all the repositories
   in the "dao" package, for "http://localhost:4200".

## Sixth Commit - Task F - July 13th, 2025, 12:00am:
1. Two "Data Transfer Objects" (DTOs) were added to the "dto"
   package: 
   1. "Purchase" with declarations for "Customer", "Cart",
      a set of "CartItem", "Vacation", "Excursion", and a
      set of "Excursion" to handle purchases for the app.
   2. "PurchaseResponse" with a declaration for an 
      "OrderTrackingNumber", to store in the database, and
      send to the user.
2. Two service files were added to the "services" package:
   "CheckoutService", and "CheckoutServiceImpl".
   They aid in transferring information between the front-end,
   back-end, and the database in the travel website app.
3. The "Customer" and "Vacation" entities were changed to
   be properly used by the "CheckoutService" and 
   "CheckoutServiceImpl" files. Specifically:
   1. A method was added to the "Vacation" entity to enable the
      addition of "Excursions" to the "Excursion" set.
   2. A method was added to the "Customer" entity to enable the
      addition of "CartItems" to the "CartItem" set.

## 7th Commit - Task G - July 11th 2025, 11:00pm:
1. Code has been added to the "RestDataConfig.java" file in the
   "config" package, to restrict HTTP methods "PUT", "POST", and
   "DELETE" to the repositories in the "dao" package. 
2. The annotation "@NonNull" from lombok was added to the 
   "PurchaseResponse.java" file, over the "orderTrackingNumber"
   declaration, to aid in testing. The "final" keyword was removed
   from the "orderTrackingNumber" declaration. Upon seeing the alert 
   "Lombok requires enabled annotation processing", the decision was
   made to enable it.
3. The "CheckoutServiceImpl.java" service class was having trouble
   accessing the properties from the "Purchase.java" dto class. So,
   the Lombok annotations "Getter" and "Setter" were added on top of 
   the "Purchase" class, but accessing the properties was still
   difficult. Perhaps adding files and code to the "Controllers" package
   will help make the code run better during testing.

## 8th Commit - Task H - July 14th 2025, 10:30am MST:
1. Writing "CheckoutController.java" did not help to make accessing
   the dto class "Purchase" easier for "CheckoutServiceImpl.java".
2. Lombok has been updated to the latest version "1.18.30" and its
   scope has been set to "provided" in the "pom.xml" file. Also,
   the "Lombok plugin" has been enabled on the Intellij Idea IDE.
   However, Lombok still seems to be malfunctioning in the "entities",
   "services", "dto", and "services" packages. So, "Getter" and "Setter"
   functions were created and used instead, especially for these files:
   1. entities: Cart, CartItem
   2. dto: Purchase, PurchaseResponse
   3. services: CheckoutService, and CheckoutServiceImpl.
3. After doing a few tests, the last problem to solve was getting the
   "orderTrackingNumber" from the "PurchaseResponse" class to be used
   by the "CheckoutServiceImpl" class. Since Lombok's "@Data" annotation
   would not work, the whole constructor had to be written from scratch,
   and made public. Then, when the program ran, it ran successfully. :)

## 9th Commit - July 19th, 2025, Tuesday, - 1:00am MST:
1. Testing on the back-end system was done with "Postman", by attempting
   to add 5 sample customers into the system. Problems were found right
   away, especially with the "StatusType" field which was solved and the
   inability of the program to turn a "CartItem" into an object. The
   front-end code will be analyzed and the entities will probably be
   updated (with full getters and setters) to fix the problem.
2. After consulting with the Course instructor, The "ExcursionCartItem.java"
   class was removed, and replaced with a "@ManyToMany" relationship
   on both collections in "CartItems" and "Excursions".
3. All the collections in the "entity" package were converted from HashSets
   into Sets, based on the "Vacation UML Class Diagram".
4. Lombok works, but the annotations for "jakarta.persistence" especially 
   for "@Table" "@Column" were all declared wrong. They were rewritten 
   based on the database table and column names (not based on the "Vacation 
   UML Class Diagram", it had errors).
5. When running the program, the api worked excellently for all tables except
   "cart", due to an error with its "status" field: "Value 'pending' is 
   outside of valid range for type java.lang.Byt".
6. The types in "StatusType.java" were also rewritten to match 
   the "status" column for the "carts" database table, and 
   "CheckoutServiceImpl.java" was rewritten to remove unnecessary
   code.
7. The error was finally fixed by adding the 
   "@Enumerated(EnumType.STRING)" annotation to the "status"
   field in "Carts.java". Later testing proved the effectiveness 
   of the method.

## 10th Commit - Task I - July 23th, 2025, Wednesday, 9:00pm MST:
1. Further testing revealed that a constructor that accepts a "String"
   value for the "customer id" was missing. when it was added, the code
   worked well in Postman, though adding customers through it was an issue.
   when customers were added through the front-end, with the back-end
   activated, the "countries" and "divisions" were missing in the 
   "add-customer" field. More work needs to be done.
2. The Customer class had a constructor added to it to accept a string value
   for an id from the URL bar, and make it the id for the class instance.
   Also, all the repositories in the "dao" package had their 
   "@RepositoryRestResource" changed by setting both the 
   "collectionResourceRel" and the "path" to the same table names in the
   database. This made the front-end code more usable, and allowed the
   number of drop-down boxes in the "countries" select box match the
   number of entries in the database's "countries" table, but the boxes were
   empty, and no matter which one I chose, the "Division" dropdown box
   was still empty. More work still needs to be done.
3. Upon Consultation with the Professor, more work needs to be done.

   1. All getters and setters need to be commented out in the entities.
   2. All the "@Data" annotations need to be replaced with the Lombok "@Getter"
      and "@Setter" annotations.
   3. Every variable and method was removed from the "Purchase" Class 
      in the dto class, except "Customer", "Cart", and "cartItems", 
      a "Set" of <CartItem>. 
   4. All the "HashSet" variables need to be converted to "Set" variables,
      unless they are in "add()" functions.
   5. Lombok and Spring boot were not properly set up to the appropriate
      versions in "pom.xml": the "annotation processing path" in lombok 
      was missing the latest version number, and the "Spring boot" 
      dependency version should have been "3.3.6" instead of "3.3.3".
   6. All the constructors that take in the url and generate the api for
      the program were simplified, based on the instructor's "Fixing the
      Add Customer Form" video, and the "DemoOnlyCountries" GitLab Project.
   7. The working code was separated from the commented out code, especially
      the getters and setters.
   8. All the "TODO" comments were cleaned up, and so were the unused 
      imports.
   9. Finally, the entire program needs to be checked for necessary updates,
      due to all the changes in the code, and the project instructions.

4. The file "CheckoutServiceImpl.java" was simpiflied to use only the
   "Customer", "Cart", "CartItem" fields from the dto package, and the
   "CartRepository" class from the dao package.
5. It was discovered that the "RestDataConfig.java" file was restricting too
   many commands, making it difficult for the program to use/add to the data.
   taking off the restrictions for the "customers", "divisions", and
   "countries" APIs enabled Postman to post placeholder customers to the 
   database, and the front-end too, enabling the customers to be formatted
   into more detailed customers.

## 11th Commit - Task J - July 29th, 2025, Tuesday 4:00pm MST:
1. When The full-stack application is run, the front-end is missing several
   important features from the back-end API, including the vacation images,
   vacation price, and other information. The only clue is this error: 
      "ERROR RuntimeError: NG0100: ExpressionChangedAfterItHasBeenCheckedError:
      Expression has changed after it was checked. Previous value for 
      '@transform': 'void'. Current value: 'open'. Find more at 
      https://angular.io/errors/NG0100".
   Although the Front-end code can't be changed, it can be analyzed to see what
   can be done to fix things.
2. One theory is that the front-end uses "Angular version 17", an outdated
   version. The latest version that should be used is "version 20", for modern
   computers and applications. However, placing an order will still be attempted.
3. 7/27/2025 4:33pm:   After consulting with the Course instructor, It was determined
   that the front-end code was not the problem: the back-end code was. Especially the
   names of the variables in the entities. the "@Table" and "@Column" annotation
   names have to follow the database names, but the actual variable names must
   follow the "Vacation UML Class Diagram". Also, the first 5 customers of the
   Program must be added through "Postman", not through the front-end.
4. 7/28/2025 11:50am:   After looking up how to format JSON in Postman online,
   5 customers were successfully entered into the program without using the
   front-end.
              1:32pm: The program was tested for use in the front end. The program
              worked excellently to place an order for a vacation in Italy, with a
              "bike tour" and a "historical tour", up until pressing the "checkout"
              button on the "cart-summary" page the program was not able to accept
              the order for some reason. The problem was on the server side, and it
              probably involved either the "customer" entity or the
              "Purchase/PurchaseResponse" dto. More work needs to be done.
              The file "CheckoutController.java" had a cross-origin link that was 
              changed from "http://localHost:4200" to "http://localhost:4200".
5. 7/29/2025 4:00pm: The problem was found: the program front-end tried to input
   data to "cart_items_excursions", a table that did not exist in the database. 
   The table "excursion-cartitem" existed, but it was never used. After creating 
   the table "cart_items_excursions" with its fields based on the front-end code:
   "cart_item_cart_item_id" and "excursions_excursion_id", the code was tested
   again, and the test was successful! 

## 12th Commit - Task J - August 1st, 2025, Friday - 2:30pm:
1. After consulting with the Course instructor, it was determined that the
   database should not be changed at all. The database was reset, and the
   customers were reinserted into the program through "Postman".
2. The "Set<Excursion> excursions" field  in the "CartItem" class was
   annotated with a "@JoinColumn" just below the "@ManyToMany" annotation.
   The "@ManyToMany" annotation over the "Set<CartItem> cartItems" field in
   the "Excursion" class had its "mappedBy" property set to "excursions".
3. After consulting with the Course instructor, a resource was found: "D288 -
   Java Bits-Configuration" which teaches how to fix the bug in the "Division"
   class keeping the "add-customer" page from adding a division to a
   customer.
   (Apparently, the name of the database column to reference the
   "County" class from the "Division" class should be "Country_ID" instead 
   of "country_id" like the database indicated. Students may have been pulling
   their hair out trying to figure out what to do until that blessed video came
   along. ::smiley::)
   (Applying the same method above to reference the "Division" class from the
   "Customer" class worked, by changing "division_id" to "Division_ID". ::grin::)
4. The Course instructor also said that the customers needed to be added to the
   program "programmatically", with a "BootStrapData.java" file, not by Postman.
   The "BootStrapData.java" file was created with 5 customers: "Spongebob",
   "Patrick", "Sandy", "Krabs", and "Squidward". Testing proved its effectiveness
   in the front-end.
5. During the final test of the code with the Professor, It was determined that
   unnecessary code was placed into the program. The code was from the
   "BootStrapData", "CheckoutController", "CartItem", "Customer", "Division",
   "Excursion", and the "CheckoutServiceImpl" files. After the code was 
   removed, testing showed a successful order with no network errors. The code is now
   ready to be submitted for evaluation.