import asyncio

async def task1():

    print("Task 1 Started") 

    await asyncio.sleep(2)

    print("Task 1 Completed...!!!")


async def task2():

    print("Task 2 Started")

    await asyncio.sleep(3)

    print("Task 2 Completed...!!!")


async def task3():

    print("Task 3 Started")

    await asyncio.sleep(1)

    print("Task 3 Completed...!!!")


async def main():

    await asyncio.gather(
        task1(),
        task2(),
        task3()
    )

    print("All Tasks Completed")


asyncio.run(main())
