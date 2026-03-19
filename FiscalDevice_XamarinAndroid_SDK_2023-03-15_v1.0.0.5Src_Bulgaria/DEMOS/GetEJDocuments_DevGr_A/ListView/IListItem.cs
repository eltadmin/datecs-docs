namespace GetEJDocuments_DevGr_A.MyListView
{
    public interface IListItem
    {
        ListItemType GetListItemType();

        string Text { get; set; }
    }
}