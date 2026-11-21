# enumerate

An experiment to find better ways to write:

```java
for (int index = 0; index < someList.size; index++) {
  var value = someList.get(index);
  // do something with index and value
}
```

or even worse, in situations where cannot use `get()`:

```java
int index = 0;
for (Iterator<T>  it = someIterable.iterator(); it.hasNext(); index++) {
  Integer value = it.next();
  // Do something with index and value
}
```

## Current state

```java
for (var e : Enumerate.enumerate(someIterable)) {
  // Do something with e.index() and e.value()
}
```

The `org.toolforger:enumerate:0.9` artifact contains the `Enumerate` class.

## Desired state

A pattern match like those in

``` java
if (o instanceof RecordType(int i, String s)) {...}
```

and

``` java
switch (o) { case RecordType(int i, String s) -> ...}
```

 but as in

```java
for (IndexedValue(int index, T value) : Enumerate.enumerate(someIterable)) {
  // Do something with index and value
}
```
