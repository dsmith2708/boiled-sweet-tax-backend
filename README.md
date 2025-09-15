
# boiled-sweet-tax-registration

This is a simple API responsible for submitting information about a new Boiled Sweet taxpayer.

## POST /submit 
The API returns a 200 OK with a JSON body containing a UTR when the 'downstream' registration call is successful.

### Example API response
200 OK `{ utr : 1234567890 }`

### How to run the service

1. Run the frontend locally using `sbt run`

### Running the tests

The tests use the ScalaTest framework, for more information see [ScalaTest](http://www.scalatest.org/).

Run the tests using `sbt test`

### Other useful commands

- `sbt clean` - cleans the project of all build files
- `sbt clean test` - cleans and runs the tests for the project
- `sbt compile` - compiles the project to new build files
- `sbt clean compile` - cleans and compiles the project
- `sbt clean compile test` - cleans, compiles and runs the tests for the project
