
def countSetBits(n):
    assert n >= 0, "only non-negative integers are allowed"
    temp = bin(n)[2:]
    return temp.count("1")
n = int(input())
try:
    print(countSetBits(n))
except AssertionError as error:
    print(error)
    print("thanks")