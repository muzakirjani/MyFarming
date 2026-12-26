# MyFarming

Spring Boot/JSP livestock management application. The current MVP is the
database-configured Sheep And Goat → Animal flow: choose a merchant, select the
Sheep And Goat package, then add, search, edit, view, and soft-delete animal
records using menu and form components loaded from MySQL.

## Run the MVP locally

Requirements: Java 17 and MySQL 8. Maven is downloaded by the included wrapper.

1. Create the local database:

   ```bash
   mysql -u root -p < daofactory/src/main/script/ddl/create_db.sql
   ```

2. Configure a local database account and an application encryption key. Do not
   reuse credentials that were previously committed to this repository:

   ```bash
   export DB_URL='jdbc:mysql://localhost:3306/farm_dev_db'
   export DB_USERNAME='root'
   export DB_PASSWORD='your-local-mysql-password'
   export FARM_SECRET_KEY='replace-with-a-random-32-character-key'
   ```

3. Build the app and start it once so Hibernate can create the tables:

   ```bash
   ./mvnw -pl farmingapp -am package
   java -jar farmingapp/target/farmingapp-1.0.war
   ```

   Stop the app after it starts successfully. The key is required because menu
   routes are encrypted. Redis and the external image CMS are optional for the
   local MVP; caching defaults to an in-memory cache and images use the local
   application path.

4. Load the repeatable demo merchant, package, menu, and form configuration:

   ```bash
   mysql -u root -p < daofactory/src/main/script/seed_mvp.sql
   ```

   The seed inserts ignore existing primary/unique-key records so rerunning the
   script won't duplicate the demo setup.

5. Start the app again and open `http://localhost:8083/farming/app/v1/merchants`, choose the seeded
   ZSF merchant, select **Sheep And Goat**, then open **Animal**. The summary
   page lists matching animals; use **Add New** to register one.

Animal form labels, types, required flags, length and pattern constraints, and
dropdown choices come from the component/sub-component tables. The server
rechecks configured required, length, regex, and dropdown rules before saving.
The summary table uses its configured list components and existing row
actions for edit, view, and soft delete.

This is a development MVP, not production authentication: the demo merchant
selector is not protected by login, and records are scoped by the selected
merchant/package session. Do not expose the app publicly until authentication,
authorization, and tenant-isolation checks are in place. Hibernate schema
updates remain enabled for development; use versioned migrations before
production.
