# U-Fund: Devotee

An online U-Fund system built in Java **21** and Angular
  
## Team

- James Ji
- Andrea Egan
- Nathaniel Jarrett
- Samuel Acquaviva


## Prerequisites

- Java **21** (Make sure to have correct JAVA_HOME setup in your environment)
- Maven
- Angular CLI **v20**


## How to run it

1. Clone the repository and go to the ufund-api directory.
2. Execute `mvn compile exec:java`
3. Go to the ufund-ui directory.
4. Execute `npm install`, then `ng serve`
5. Point your browser to `http://localhost:4200/`


## Known bugs and disclaimers

Document any known bug or nuisance.
If any shortcomings, make clear what these are and where they are located.

## How to test it

The Maven build script provides hooks for run unit tests and generate code coverage
reports in HTML.

To run tests on all tiers together do this:

1. Execute `mvn clean test jacoco:report`
2. Open in your browser the file at `PROJECT_API_HOME/target/site/jacoco/index.html`

To run tests on a single tier do this:

1. Execute `mvn clean test-compile surefire:test@tier jacoco:report@tier` where `tier` is one of `controller`, `model`, `persistence`
2. Open in your browser the file at `PROJECT_API_HOME/target/site/jacoco/{controller, model, persistence}/index.html`

To run tests on all the tiers in isolation do this:

1. Execute `mvn exec:exec@tests-and-coverage`
2. To view the Controller tier tests open in your browser the file at `PROJECT_API_HOME/target/site/jacoco/model/index.html`
3. To view the Model tier tests open in your browser the file at `PROJECT_API_HOME/target/site/jacoco/model/index.html`
4. To view the Persistence tier tests open in your browser the file at `PROJECT_API_HOME/target/site/jacoco/model/index.html`

*(Consider using `mvn clean verify` to attest you have reached the target threshold for coverage)
  
  
## How to generate the Design documentation PDF

1. Access the `PROJECT_DOCS_HOME/` directory
2. Execute `mvn exec:exec@docs`
3. The generated PDF will be in `PROJECT_DOCS_HOME/` directory


## How to setup/run/test program 
1. Tester, first obtain the Acceptance Test plan.
2. Execute `mvn compile exec:java` in the ufund-api directory.
3. Execute `npm install`, then `ng serve` in the ufund-ui directory.
4. Point your browser to `http://localhost:4200/`
5. Follow the checklist on the spreadsheet and test each story.

## License

MIT License

See LICENSE for details.
