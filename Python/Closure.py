def counter():

    count = 0

    def increment():

        nonlocal count

        count += 1 

        return count
    
    return increment


result = counter()

print("Count:", result())
print("Count:", result())
print("Count:", result())
print("Count:", result())
print("Count:", result())
