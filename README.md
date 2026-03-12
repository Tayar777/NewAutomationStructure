selenium
1:add dependency

TestNG
1:add dependency

Maven
1:install maven

Screenshots
1:src/main/java/utils/ScreenshotUtils:to configure the screenshot
2:src/test/java/listeners/TestListener:it takes a screenshot for each test case either passed or failed
3:src/main/resources/META-INF/servicesSections/org.testng.ITestNGListener:this file to make the listener visible to all the test classes
4:src/test/resources/test-output/screenshots:this directory includes the screenshots taken

config.properties
1:src/main/resources/config-test.properties:this file contains the environment configurations "test" or "dev" or more
2:src/main/java/utils/ConfigReader:this class is to read the config.properties and to choose which environment "test" or "dev" to be read
3:src/test/java/Base/BaseTest:in the "setUp" function we have to get the config.properties data

testdata json/.properties
1:add json dependency
2:src/test/resources/testdata/users.json: this is a json file contains the test data like user credentials
3:src/main/java/utils/JsonReader: this class is to read the json data
4:src/test/java/loginPage/LoginPageTest: or any other test class - inside the method that will read the json data we have to get the data as string
5:src/test/properties/testdata/attachments.properties
6:src/main/java/utils/PropertyReader: this is to read all the properties files inside the test/resources
7:src/test/listeners/TestListener: to add loadProperties function onExecutionStart
8:4:src/test/java/loginPage/LoginPageTest: or any other test class - inside the method that will read the properties data we have to get the data as string

allure report (visit allure website to follow the installation)
1:Make sure Node.js is installed
2:install allure report
3:integrate allure with the framework "testNG" by the following:
4:add allure dependency:one line in the properties + the dependency management + the dependency itself
5:add aspectj dependency:one line in properties + the plugin + the dependency itself
6:src/main/java/utils/AllureUtils: to delete the previous report and create the new one
7:src/test/java/listeners/TestListener
8:src/main/java/utils/ScreenshotUtils:to add screenshots to the report
9:after tests run, it creates "allure-results" that contains json files, and it creates "allure-report" that contains the HTML report

log4j (visit Apache Log4j website to follow the installation)
1:add three dependencies, log4j core-log4j api-log4j slf4j
2:src/main/resources/log4j2.properties
3:src/main/java/utils/LogUtils.java

parallel execution
1:parallelExecution.xml - make sure that thread-count="2" is equal to the number of threads you want to run
2:src/test/java/Base/BaseTest.java: change the setUp and tearDown methods annotation to "BeforeMethod"
3:make sure to use the method tearDown() to avoid drivers overlapping within different threads
4:the best approach to run parallel execution suite, is using pipelines not running it local on your machine

driver


components


pages


constants


utils


servicesSections


CI/CD




attachments