"""
This file is created to prepare 2700+ rows of data for Smart Patent App.
The original dataset is 2019.csv from https://www.kaggle.com/datasets/aryansingh0909/indian-patent-dataset
I removed most of the columns and kept only the necessary information.
I also removed invalid entries, such as those with empty applicants or non-English titles.

Author: Wenyu Dai
"""

import pandas as pd
import random
from datetime import datetime

# 1. Read 2019.csv
csv_path = "./2019.csv"
df = pd.read_csv(csv_path)
print("Total rows in CSV:", len(df))

# 2. Remove duplicate values in "Title"
df_unique = df.drop_duplicates(subset="Title")

# 3. Pick 3000 records randomly
df_sampled = df_unique.sample(n=3000, random_state=42).copy()

# 4. Define a function that generates new Application Number based on Application Date
def generate_app_number(app_date_str):
    try:
        dt = datetime.strptime(app_date_str, "%d/%m/%Y")
        date_part = dt.strftime("%Y%m%d")
    except Exception as e:
        print(f"Error parsing date '{app_date_str}':", e)
        return None
    time_part = f"{random.randint(0, 23):02}{random.randint(0, 59):02}{random.randint(0, 59):02}"
    return date_part + time_part

df_sampled["Application Number"] = df_sampled["Application Date"].apply(generate_app_number)
print("Number of valid rows after processing Application Number:", df_sampled["Application Number"].notnull().sum())

# 5. Update Application Number
df_sampled["Application Number"] = df_sampled["Application Date"].apply(generate_app_number)

# 6. Remove record if generation failed
df_sampled = df_sampled[df_sampled["Application Number"].notnull()]

# 7. Convert to json file and save
print(df_sampled.head())
df_sampled["Application Number"] = df_sampled["Application Number"].astype(str)
duplicate_values = df_sampled[df_sampled.duplicated(subset="Application Number", keep=False)]["Application Number"].unique()
# As Application numbers were generated randomly, check if there's any duplications
print("Duplicate Application Number：", duplicate_values)
df_sampled_final = df_sampled.drop_duplicates(subset="Application Number")

json_output_path = "./random_2500.json"
#df_sampled.to_json(json_output_path, orient="records", force_ascii=False, indent=2)

json_str = df_sampled_final.to_json(orient="records", force_ascii=False, indent=2)
json_str_no_slash_escaping = json_str.replace("\\/", "/")

with open(json_output_path, "w", encoding="utf-8") as f:
    f.write(json_str_no_slash_escaping)

print(f"In the end, {len(df_sampled_final)} rows of data are saved in {json_output_path}")
print("Output JSON file saved to:", json_output_path)
