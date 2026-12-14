public int consolidate()
{
    int count = 0;

    for (int i = 0; i < items.size(); i++)
    {
        for (int j = items.size() - 1; j > i; j--)
        {
            if (items.get(i).getName().equals(items.get(j).getName()))
            {
                items.get(i).addQuantity(items.get(j).getQuantity());
                items.remove(j);
                count++;
            }
        }
    }

    return count;
}
