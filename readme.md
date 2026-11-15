# Campus Workshop Booking App

## How to Prepare the Repo:
After downloading the repo, if you have not done these steps, the app will not compile or run properly.
Please follow the steps below if there is issues with the SQL server.

* Make sure you have a local hostable version of MySql on your system and that you have admin access, this guide will not describe how to do that as it is very specific to an individual user.
1. Use your preferred SQL workbench app (ex DataGrip, SqlWorkbench ect.)
   * Confirm the database configurations and names in src/main/resources/application.properties. the default will be DB: CampusWorkshopBooking User: workshop_admin, Password: admin
2. In the workbench, create a new database named ###`CampusWorkshopBooking`. Use the following SQL Command:
### `CREATE DATABASE CampusWorkshopBooking;`
### `CREATE USER 'workshop_admin'@'localhost' IDENTIFIED BY 'admin';`
### `GRANT ALL privileges ON CampusWorkshopBooking.* TO 'workshop_admin'@'localhost';`
3. After database creation, clone the repo, and open using InteliJIdea.
4. Open in InteliJ, and select the Option that says "Current File" on the top of the IDE
5. Select Edit Configurations, and add new with the + in the top left corner, then search for SpringBoot, Set the name something like "CampusWorkshopServer", then select main class to HpJtSj.CampusWorkshopBooking.CampusWorkshopBookingApplication
6. On the Right Side, open the M (Maven) Button and refresh the dependency list to download the required dependencies.
7. Select the Database Icon above the Maven Icon, and click the +. then data source, then Mysql 
8. Set Name to: `campusworkshopbooking@localhost` and set URL to `jdbc:mysql://localhost:3306/campusworkshopbooking`
9. 