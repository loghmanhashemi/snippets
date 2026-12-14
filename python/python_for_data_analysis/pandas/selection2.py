import pandas as pd
import numpy as np
obj = pd.Series(np.arange(4.), index=["a", "b", "c", "d"])
print(obj)
print(obj.loc[["b", "a", "d"]])
obj1 = pd.Series([1, 2, 3], index=[2, 0, 1])
print(obj1)
obj2 = pd.Series([1, 2, 3], index=["a", "b", "c"])
print(obj2)
print(obj1[[0, 1, 2]])
print(obj2[[0, 1, 2]])
"""
a    0.0
b    1.0
c    2.0
d    3.0
dtype: float64
b    1.0
a    0.0
d    3.0
dtype: float64
2    1
0    2
1    3
dtype: int64
a    1
b    2
c    3
dtype: int64
0    2
1    3
2    1
dtype: int64
/home/loghman/snippets/python/python_for_data_analysis/pandas/selection2.py:11: FutureWarning: Series.__getitem__ treating keys as positions is deprecated. In a future version, integer keys will always be treated as labels (consistent with DataFrame behavior). To access a value by position, use `ser.iloc[pos]`
  print(obj2[[0, 1, 2]])
a    1
b    2
c    3
dtype: int64

"""