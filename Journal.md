# Journal
Phase 1
I made the initial variables of the class private so that they can
only be accessed from in that class. This protects them from being changed directly
by another class or within the main program. The methods use public modifiers so 
the value of the variables can be retrieved and printed by the main program
without accessing them directly.

Phase 2
I set the super class attributes using the keyword super in the constructor, and using super
in the toString method. You can use the setter method or direct assignment method.

Phase 3
It affects the subclass by returning an exception method to let me know it is an invalid value. It is a good way to handle 
things, because it doesn't make sense for any item to have a negative dollar amount.