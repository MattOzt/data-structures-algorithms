"""
Pseudo-Random Number Generator — Repeat Finder

Uses a Linear Congruential Generator (LCG) to produce pseudo-random numbers.
Seeds the generator with the user's student number, then counts how many
calls are needed before 10 unique repeated numbers are found.
"""

initialised = False


class Pseudo:
    """Linear Congruential Generator (LCG) for pseudo-random number generation."""

    def __init__(self):
        self.modulus = 2 ** 32
        self.a = 1664525
        self.c = 1013904223
        self.seed = 1234567

    def next(self, limit):
        """Generate the next pseudo-random number in range [0, limit)."""
        self.seed = (self.a * self.seed + self.c) % self.modulus
        return self.seed % limit


p = Pseudo()


def nextNumber():
    """Return next pseudo-random number 0-999, seeding with student number on first call."""
    global initialised, p
    if not initialised:
        number = input("Please enter your student number: ")
        p.seed = int(number)
        initialised = True
    return p.next(1000)


seen = set()
repeats = set()
count = 0
repeat_count = 0

# Keep generating numbers until 10 unique repeats are found
while repeat_count < 10:
    num = nextNumber()
    count += 1

    if num in seen:
        if num not in repeats:
            repeats.add(num)
            repeat_count += 1
            print(repeats)
    else:
        seen.add(num)

print("After", count, "calls to the next number")
