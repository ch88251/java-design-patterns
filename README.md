# Java Design Patterns

## Visitor Pattern

The Visitor design pattern is a behavioral design pattern that allows you to
introduce new operations to an existing object hierarchy without modifying the
classes in that hierarchy every time you introduce an operation.

It is particularly useful when:

* You have several different types of objects that share a common interface.
* You need to perform different operations depending on the concrete object type.
* Your object hierarchy is relatively stable, but the operations performed on those objects frequently change.
* You want to avoid cluttering domain classes with unrelated responsibilities.

### Class Diagram

![Class Diagram](uml/visitor-pattern.png)
