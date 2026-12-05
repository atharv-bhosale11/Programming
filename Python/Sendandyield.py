def square_generator():

    while True:

        number = yield

        if number is None:
            break

        result = number ** 2

        print("Square:", result)


generator = square_generator()

next(generator)

generator.send(5)
generator.send(10)
generator.send(15)
generator.send(20)

generator.close()

print("Generator Completed.")
