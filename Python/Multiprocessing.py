import multiprocessing
import os


def task1():
    for i in range(1, 6):
        print("Task 1:", i, "| Process ID:", os.getpid())


def task2():
    for i in range(1, 6):
        print("Task 2:", i, "| Process ID:", os.getpid())
 

def task3():
    for i in range(1, 6):
        print("Task 3:", i, "| Process ID:", os.getpid())


if __name__ == "__main__":

    p1 = multiprocessing.Process(target=task1)
    p2 = multiprocessing.Process(target=task2)
    p3 = multiprocessing.Process(target=task3)

    p1.start()
    p2.start()
    p3.start()

    p1.join()
    p2.join()
    p3.join()

    print("All Processes Completed.")
