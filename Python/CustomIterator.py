class NumberIterator:

    def __init__(self, limit):
        self.limit = limit
        self.current = 1

    def __iter__(self):
        return self 

    def __next__(self):

        if self.current <= self.limit:
            result = self.current
            self.current += 1
            return result

        else:
            raise StopIteration
          
numbers = NumberIterator(5)

for num in numbers:
    print(num)
