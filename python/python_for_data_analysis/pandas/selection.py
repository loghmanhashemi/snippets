import pandas as pd
import numpy as np
obj = pd.Series(np.arange(4.), index=["a", "b", "c", "d"])
print(obj)
print(obj["b"])
print(obj[1])
print(obj[2:4])
print(obj[["b", "a", "d"]])
print(obj[[1,3]])
print(obj[obj < 2])

"""
a    0.0
b    1.0
c    2.0
d    3.0
dtype: float64
1.0
/home/loghman/snippets/python/python_for_data_analysis/pandas/selection.py:6: FutureWarning: Series.__getitem__ treating keys as positions is deprecated. In a future version, integer keys will always be treated as labels (consistent with DataFrame behavior). To access a value by position, use `ser.iloc[pos]`
  print(obj[1])
1.0
c    2.0
d    3.0
dtype: float64
b    1.0
a    0.0
d    3.0
dtype: float64
/home/loghman/snippets/python/python_for_data_analysis/pandas/selection.py:9: FutureWarning: Series.__getitem__ treating keys as positions is deprecated. In a future version, integer keys will always be treated as labels (consistent with DataFrame behavior). To access a value by position, use `ser.iloc[pos]`
  print(obj[[1,3]])
b    1.0
d    3.0
dtype: float64
a    0.0
b    1.0
dtype: float64

"""