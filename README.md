# dcit201-assignment1-java-22488186

# Student
Fafanyo Romeo Vuvla 22488186

# Link to repository 
https://github.com/fv-Romeo'/dcit201-assignment1-java-22488186/

# How to run  
javac *.java
java WalletTest


# Output to question
This is a valid deposit: true
This is an invalid deposit: false
Withdrawal with wrong pin: false
Successful withdrawal: true
Demo transfer between wallets: true
Withdrawal larger than balance: false
Depositing for daily limit test: true
Withdrawal greater than daily limtit attempt: false
Pin change: true
Trying withdrawal with old pin: false
Trying withdrawal with new pin: true
Invalid phone number: Invalid phoneNumber
Mike Johnson (050****838): GHS 5004.00
Queen Nelson (024****524): GHS 7.00

# Answers to README questions
# Question 1
The class has no setBalance() method because, if included individuals would have the ability to alter account balances without having to go through the conditions that are made for all the other methods that alter the account balance.

There is no getPin() method because it might provide attackers with the ability to get the pin of individuals illegally.

Balance is not made public for personal security reasons for wallet holders.

# Question 2
-Vehicle
|-Trotro
|-Taxi
|-IntercityBus
|-------|
|-----VipBus

Compiler error
```

Taxi.java:31: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber(){
                  ^
  overridden method is final
1 error
```

The compiler is basically saying that a final method has been created already with the same name hence another one cannot be created to override it

# Question 3
Compile-time is where Java picks a method while compiling, based on the arguments. Run-time is where the choice depends on the actual object while the program runs. Find one of each in your code.
Each prints the correct role because each employee is declared with its type during creation and has the right methods to override and provide the correct answer.

# Question 4
Why Notification is an Abstract Class

Notification is an abstract class because it represents
a general notification.

It contains common fields such as recipient and message,
as well as common methods such as send().

However, different notification channels have different
implementations of getChannel(), isValidRecipient()
and getCost().

Therefore, Notification declares these methods as abstract
and allows its subclasses to implement them.

## Why Schedulable is an Interface

Schedulable is an interface because it defines a behaviour
that different classes can implement.

Both SmsNotification and EmailNotification can be scheduled,
but PushNotification cannot.

Using an interface allows classes to implement scheduling
without forcing every notification type to support it.

## Attempting to Instantiate Notification

```
Example:

public class Main {
    public static void main(String[] args) {
        Notification notification =
            new Notification("0241234567", "Hello");
    }
}
```

Compiler Error

The compiler produces an error similar to:

Notification is abstract; cannot be instantiated.

Explanation of the Error

The Notification class is abstract.

Abstract classes cannot be instantiated directly using
the new keyword.

This is because Notification contains abstract methods
that do not have implementations.

A concrete subclass must implement all the abstract methods
before an object can be created.

For example:

Notification notification =
    new SmsNotification("0241234567", "Hello");

This works because SmsNotification provides implementations
for all the abstract methods inherited from Notification.

# AI usage
I used AI to explain concepts and error messages, it gave some hints and unrelated examples, it also reviewed my code froms screenshots and pointed out what to fix.