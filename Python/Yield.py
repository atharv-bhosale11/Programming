def fibonacci(n):

    a = 0
    b = 1

    for i in range(n):
        yield a
 
        a, b = b, a + b

terms = 10

result = fibonacci(terms)

for num in result:
    print(num, end=" ")
