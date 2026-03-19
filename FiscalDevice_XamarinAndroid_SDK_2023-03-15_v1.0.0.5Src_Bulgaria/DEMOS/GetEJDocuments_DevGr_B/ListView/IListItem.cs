namespace GetEJDocuments_DevGr_B.MyListView
{
    public interface IListItem
    {
        ListItemType GetListItemType();

        string Text { get; set; }
    }
}