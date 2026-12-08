import pandas as pd
import numpy as np
frame = pd.DataFrame(np.arange(9).reshape((3, 3)),
                     index=["a", "c", "d"],
                     columns=["Ohio", "Texas", "California"])
print(frame)
print(frame.loc[["a", "d", "c"], ["California", "Texas"]])
"""
   Ohio  Texas  California
a     0      1           2
c     3      4           5
d     6      7           8
   California  Texas
a           2      1
d           8      7
c           5      4

"""