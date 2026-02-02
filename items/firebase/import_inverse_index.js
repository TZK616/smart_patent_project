/**
 * Import local json file to database.
 *
 * @author Wenyu Dai
 */
const admin = require('firebase-admin');
const fs = require('fs');

// init Firebase
const serviceAccount = require('./serviceAccountKey.json');

admin.initializeApp({
  credential: admin.credential.cert(serviceAccount)
});

const db = admin.firestore();

// read json
const data = JSON.parse(fs.readFileSync('invertedindexavltree.json', 'utf8'));

// import
async function importData() {
  const chunkSize = 500;
  const keys = Object.keys(data);

  for (let i = 0; i < keys.length; i += chunkSize) {
    const batch = db.batch();
    const chunk = keys.slice(i, i + chunkSize);

    for (const key of chunk) {
      const collectionRef = db.collection('inverted_index');
      const docRef = collectionRef.doc(key);
      batch.set(docRef, { doc_ids: data[key] });
    }

    await batch.commit();
    console.log(`Batch ${Math.floor(i / chunkSize) + 1} imported`);
  }
}


importData().catch(console.error);

