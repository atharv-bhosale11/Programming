numbers = [10, 15, 20, 30, 45, 50, 60, 75, 90]

result = [num ** 3 for num in numbers if num % 3 == 0 and num % 5 == 0]

print("Original List:", numbers)
print("Numbers Divisible by 3 and 5:", [num for num in numbers if num % 3 == 0 and num % 5 == 0])
print("Cubes:", result)
