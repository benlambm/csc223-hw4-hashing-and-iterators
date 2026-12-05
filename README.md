# CSC 223 Coding Homework 4: Hashing and Iterators

You will remove items from a collection with an iterator, write `hashCode`
and `equals` for a class, and then finish a small hash set that calls those
two methods the way Java's `HashSet` does. The project comes with unit
tests that tell you when each one works.

## What you need

**Eclipse IDE for Java Developers**, a current release. It brings its own
Java and Git, and this project brings its own copy of JUnit, so there is
nothing else to install.

## Import the project into Eclipse

1. Copy this address:

   ```text
   https://github.com/benlambm/csc223-hw4-hashing-and-iterators.git
   ```

2. In Eclipse, choose **File → Import…**
3. Open the **Git** folder, choose **Projects from Git (with smart import)**,
   then **Next**.
4. Choose **Clone URI**, then **Next**.
5. Paste the address into the **URI** box if Eclipse has not already filled
   it in. Leave the user and password boxes empty.
6. Click **Next** on each screen to accept the defaults, then **Finish**.

The project `csc223-hw4-hashing-and-iterators` appears in the Package
Explorer with no error marks. `NameFilter.java` has a yellow warning mark,
because it imports `Iterator` and does not use it yet. The mark goes away
when you write task 1.

## What is in the project

All six classes are in one package, `edu.vwcc.csc223mod4`, inside the `src`
folder.

| File | What it is | What it holds |
| --- | --- | --- |
| `IteratorDemo.java` | Worked example | `totalLength` and `removeName`, two loops written with an `Iterator` |
| `Car.java` | Worked example | Gaddis's `Car` class, with `hashCode` and `equals` |
| `SimpleListSet.java` | Worked example | a set kept in one list and searched from the front |
| `NameFilter.java` | **Your task** | the method `removeShortNames` |
| `Employee.java` | **Your task** | the `Employee` class, which needs `hashCode` and `equals` |
| `SimpleHashSet.java` | **Your task** | a small hash set, which needs `add` and `contains` |

The three worked examples are complete. `IteratorDemo` and `Car` come from
Gaddis sections 18.1 and 18.3, and `SimpleListSet` is the slow search that
the start of section 18.3 describes. Read them first: `IteratorDemo` is the
model for task 1, `Car` is the model for task 2, and `SimpleListSet` is the
model for task 3.

The `test` folder holds one test file for each class, such as
`CarTest.java` for `Car.java`. The `lib` folder holds JUnit. Leave both
folders as they are.

## Your tasks

| # | What to write | File | Read first | Tests |
| --- | --- | --- | --- | --- |
| 1 | `removeShortNames` | `NameFilter.java` | Gaddis 18.1 | 12 |
| 2 | `hashCode` and `equals` | `Employee.java` | Gaddis 18.3 | 12 |
| 3 | `add` and `contains` | `SimpleHashSet.java` | Gaddis 18.3 | 12 |

In each file:

1. Read the comment above the class and above each method.
2. Find each line marked `// TODO`. Delete the `throw` line below it and
   write your code there.
3. Run that file's tests until they all pass.

In task 3, write `add` first, because most of the tests add elements before
they check anything. `buckets.get(bucketIndex(e))` is the bucket where `e`
belongs. After that line, the work is the same as in `SimpleListSet`.

The two sets differ in how much searching they do:

| Class | Calls `hashCode` | Calls `equals` |
| --- | --- | --- |
| `SimpleListSet` | never | on every element it holds, if it has to |
| `SimpleHashSet` | once, to find the bucket | only on the elements in that one bucket |

That is why a hash set stays fast as it grows, and why a class must have a
correct `hashCode` and `equals` before its objects go into one.

Three rules:

- Task 1: use an `Iterator` and its `remove` method. Do not call
  `removeIf`, `removeAll`, `retainAll`, a stream, or the collection's own
  `remove`.
- Task 3: do not use `HashSet`, `HashMap`, or any other set or map class
  from `java.util`. Leave the methods marked complete as they are.
- Keep every class header and method header exactly as given, and do not
  change the test files. Your work is graded with the original tests.

## Run the unit tests

1. In the Package Explorer, right-click the project.
2. Choose **Run As → JUnit Test**.

The JUnit view opens and shows a bar. Green means every test passed. Red
means at least one did not.

To run the tests for one class only, right-click its test file, such as
`EmployeeTest.java`, and choose **Run As → JUnit Test**.

**On a fresh copy, 18 tests pass and 36 do not.** That is the correct
starting point. The 18 belong to the worked examples. The 36 are your three
tasks.

Click any test with a mark on it to see what went wrong.

| Message | What it means |
| --- | --- |
| `add is not written yet` | The `throw` line is still in the method. |
| `expected: <true> but was: <false>` | The test wanted true. Your method returned false. |
| `ConcurrentModificationException` | The loop removed a name with the collection's own `remove` method. Use the iterator's `remove`. |
| `IllegalStateException` | `remove` was called before `next`, or twice after one `next`. |
| `Use the iterator's remove method` | Task 1 removed names without the iterator. |
| `ClassCastException` | `equals` cast the object before checking it with `instanceof`. |
| `timed out after 2 seconds` | Your loop never ends. A loop that calls `hasNext` must also call `next`. |

You are finished when the JUnit view shows **Runs: 54/54**, **Errors: 0**,
and **Failures: 0**.

## Submit

Submit a zip file of your `src` folder.

1. Save everything with **File → Save All**, then run the tests one last
   time.
2. In the Package Explorer, right-click the `src` folder and choose
   **Show In → System Explorer**. A file window opens with `src` selected.
3. Zip the `src` folder:
   - **Windows:** right-click `src`, then **Compress to → ZIP File**. On
     older versions of Windows, choose **Send to → Compressed (zipped)
     folder**.
   - **Mac:** right-click `src`, then **Compress "src"**.
4. Upload `src.zip` to the Coding Homework 4 assignment in Canvas.
