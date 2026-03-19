namespace GetEJDocuments_DevGr_C.MyListView
{
    public interface IListItem
    {
        ListItemType GetListItemType();

        string Text { get; set; }
    }
}