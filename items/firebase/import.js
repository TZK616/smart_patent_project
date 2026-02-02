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
const data = JSON.parse(fs.readFileSync('user_data.json', 'utf8'));

// import
async function importData() {
  const chunkSize = 500;
  for (let i = 0; i < data.length; i += chunkSize) {
    const batch = db.batch();
    const chunk = data.slice(i, i + chunkSize);

    for (const item of chunk) {
      const docId = item["username"];
      const docRef = db.collection('users').doc(docId);
      batch.set(docRef, item);
    }

    await batch.commit();
    console.log(`Batch ${i / chunkSize + 1} imported`);
  }
  console.log('All data imported successfully');
}

importData().catch(console.error);

