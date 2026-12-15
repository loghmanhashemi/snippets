"""
Since loc operator indexes exclusively with labels, there is also an iloc operator
that indexes exclusively with integers to work consistently whether or not the index
contains integers
"""
import pandas as pd
import numpy as np
obj1 = pd.Series([1, 2, 3], index=[2, 0, 1])
obj2 = pd.Series([1, 2, 3], index=["a", "b", "c"])
print(obj2)
print(obj2.loc[["a", "b"]])
#obj2.loc[[0, 1]] #cause error 
# KeyError: "None of [Index([0, 1], dtype='int64')] are in the [index]"
print(obj1.iloc[[0, 1, 2]])
print(obj2.iloc[[0, 1, 2]])
print(obj2.iloc[[1, 2, 0]])
"""
a    1
b    2
c    3
dtype: int64
a    1
b    2
dtype: int64
2    1
0    2
1    3
dtype: int64
a    1
b    2
c    3
dtype: int64
b    2
c    3
a    1
dtype: int64

"""