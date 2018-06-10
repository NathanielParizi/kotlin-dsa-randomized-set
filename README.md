# Insert Delete GetRandom O(1) in Kotlin

Keep one list slot per distinct value. Move the last item into a removed slot and repair its index. Uniform slot selection samples members equally.

## Big O complexity

Insert and remove take O(1) expected amortized time; random sampling takes O(1) expected time. Logical space is O(n).

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
9
```
