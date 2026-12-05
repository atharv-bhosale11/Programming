def display(self):
    print("Welcome to Dynamic Class Creation!")

    print("Name:", self.name)

    print("Age:", self.age)

# Creating Class Dynamically

Student = type(
    "Student",
     (),
    {
        "name": "Aman",
        "age": 27,
        "display": display
    }
)

obj = Student()

obj.display()
