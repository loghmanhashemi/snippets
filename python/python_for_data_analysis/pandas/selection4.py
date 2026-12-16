import numpy as np
import pandas as pd
obj2 = pd.Series([1,2,3],index=["a","b","c"])
print(obj2)
print(obj2.loc["b":"c"]) # equals: print(obj2.loc[["b","c"]])
data = pd.DataFrame(np.arange(16).reshape((4, 4)),
                    index =["Ohio", "Colorado", "Utah", "New York"],
                    columns = ["one", "two", "three", "four"])


print(data[:2])
print(data[data["three"] > 5])
print(data < 5)
data[data < 5] = 0
print(data)
"""
a    1
b    2
c    3
dtype: int64
b    2
c    3
dtype: int64
          one  two  three  four
Ohio        0    1      2     3
Colorado    4    5      6     7
          one  two  three  four
Colorado    4    5      6     7
Utah        8    9     10    11
New York   12   13     14    15
            one    two  three   four
Ohio       True   True   True   True
Colorado   True  False  False  False
Utah      False  False  False  False
New York  False  False  False  False
          one  two  three  four
Ohio        0    0      0     0
Colorado    0    5      6     7
Utah        8    9     10    11
New York   12   13     14    15

"""