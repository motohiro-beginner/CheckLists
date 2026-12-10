//@ts-check
/**
 * @typedef {Object} OneCheckListViewDTO
 * @property {string} checkListId,
 * @property {string} checkListName,
 * @property {OneItemsViewDTO[]} items,
 * @property {string} createdAt
 */
/**
 * @typedef {Object} OneItemsViewDTO
 * @property {string} itemId,
 * @property {string} itemName,
 * @property {boolean} isChecked
 */
export async function oneCheckListFakeFetch(){
    return {
        ok: true,
        status: 200,
        json: async () => ({
            checkListId: "1",
            checkListName: "買い物",
            items: [
                {
                    itemId: "1",
                    itemName: "りんご",
                    isChecked: true
                },
                {
                    itemId: "2",
                    itemName: "みかん",
                    isChecked: false
                }
            ],
            createdAt: "2026/01/01"
        })
    }
}