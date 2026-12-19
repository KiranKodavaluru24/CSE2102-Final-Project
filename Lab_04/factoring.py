def trial_division(n):
    """Prime factors of n in ascending order"""
    factors = []
    while n % 2 == 0:
        factors.append(2)
        n //= 2
    p = 3
    while p * p <= n:
        while n % p == 0:
            factors.append(p)
            n //= p
        p += 2
    if n > 1:
        factors.append(n)
    return factors


def factors_of(n):
    if n < 1:
        raise ValueError("n must be a positive integer")
    if n == 1:
        return [1]
    prime_factors = trial_division(n)
    if len(prime_factors) == 1:
        return prime_factors
    return [1] + prime_factors