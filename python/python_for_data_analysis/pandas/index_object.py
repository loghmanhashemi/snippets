import pandas as pd
import numpy as np
obj = pd.Series(np.arange(3), index=["a", "b", "c"])
index = obj.index
print(index)
print(index[1:])
#index[1] = "d" # raise TypeError("Index does not support mutable operations")
labels = pd.Index(np.arange(3))
print(labels)
obj2 = pd.Series([1.5, -2.5, 0], index=labels)
print(obj2)
print("----------------")
print(obj2.index is labels) #checks whether obj2.index and labels refer to the exact same Python object in memory. 
"""
Index(['a', 'b', 'c'], dtype='object')
Index(['b', 'c'], dtype='object')
Index([0, 1, 2], dtype='int64')
0    1.5
1   -2.5
2    0.0
dtype: float64
----------------
True

"""