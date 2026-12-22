"""
In Python, negative indexing means accessing elements relative to the end.
Pandas interprets -1 as an index label, not necessarily as a position.
The correct way: use iloc

loc[]	Access by index label
iloc[]	Access by integer position

    """
import pandas  as pd
import numpy as np
ser = pd.Series(np.arange(3.))
print(ser)
# print(ser[-1]) cause error
"""
Working with pandas objects indexed by integers can be a stumbling block for new
users since they work differently from built-in Python data structures like lists and
tuples
"""

#On the other hand, with a noninteger index, there is no such ambiguity:

ser2 = pd.Series(np.arange(3.), index=["a", "b", "c"])
print(ser2)
print(ser2[-1])
print(ser.iloc[-1])
#On the other hand, slicing with integers is always integer oriented:
print(ser[:2])
#As a result of these pitfalls, it is best to always prefer indexing 
# with loc and iloc to avoid ambiguity.