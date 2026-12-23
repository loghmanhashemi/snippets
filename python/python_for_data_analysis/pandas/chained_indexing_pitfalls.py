import pandas as pd
import numpy as np
data = pd.DataFrame(np.arange(16).reshape((4, 4)),
   index=["Ohio", "Colorado", "Utah", "New York"],
   columns=["one", "two", "three", "four"])
print(data)
print("---------------")
print(data.loc[:, "one"])
print("---------------")
data.loc[:, "one"] = 1

print(data)
print("---------------")
data.iloc[2] = 5
print(data)
print("---------------")
data.loc[data["four"] > 5] = 3
print(data)
print("---------------")
print(data.loc[data.three == 5]["three"])
#data.loc[data.three == 5]["three"] = 6 # assign the copy 
print("---------------")
print(data)
print("---------------")
data.loc[data.three == 5, "three"] = 6 # assign the original data
print("---------------")
print(data)
print("---------------")

"""
           one  two  three  four
Ohio        0    1      2     3
Colorado    4    5      6     7
Utah        8    9     10    11
New York   12   13     14    15
---------------
Ohio         0
Colorado     4
Utah         8
New York    12
Name: one, dtype: int64
---------------
          one  two  three  four
Ohio        1    1      2     3
Colorado    1    5      6     7
Utah        1    9     10    11
New York    1   13     14    15
---------------
          one  two  three  four
Ohio        1    1      2     3
Colorado    1    5      6     7
Utah        5    5      5     5
New York    1   13     14    15
---------------
          one  two  three  four
Ohio        1    1      2     3
Colorado    3    3      3     3
Utah        5    5      5     5
New York    3    3      3     3
---------------
Utah    5
Name: three, dtype: int64
---------------
          one  two  three  four
Ohio        1    1      2     3
Colorado    3    3      3     3
Utah        5    5      5     5
New York    3    3      3     3
---------------
---------------
          one  two  three  four
Ohio        1    1      2     3
Colorado    3    3      3     3
Utah        5    5      6     5
New York    3    3      3     3
---------------

"""
